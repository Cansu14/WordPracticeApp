package com.example.wordpracticeapp.data.local

import kotlinx.cinterop.BetaInteropApi
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.addressOf
import kotlinx.cinterop.alloc
import kotlinx.cinterop.memScoped
import kotlinx.cinterop.ptr
import kotlinx.cinterop.usePinned
import kotlinx.cinterop.value
import platform.CoreFoundation.CFDictionaryRef
import platform.CoreFoundation.CFTypeRefVar
import platform.Foundation.CFBridgingRelease
import platform.Foundation.CFBridgingRetain
import platform.Foundation.NSData
import platform.Foundation.create
import platform.Security.SecItemAdd
import platform.Security.SecItemCopyMatching
import platform.Security.SecItemDelete
import platform.Security.errSecSuccess
import platform.Security.kSecAttrAccount
import platform.Security.kSecAttrAccessible
import platform.Security.kSecAttrAccessibleAfterFirstUnlockThisDeviceOnly
import platform.Security.kSecAttrService
import platform.Security.kSecClass
import platform.Security.kSecClassGenericPassword
import platform.Security.kSecMatchLimit
import platform.Security.kSecMatchLimitOne
import platform.Security.kSecReturnData
import platform.Security.kSecValueData
import platform.posix.memcpy

@OptIn(ExperimentalForeignApi::class, BetaInteropApi::class)
internal class KeychainStringStore : SecureStringStore {
    override fun get(key: String): String? = memScoped {
        val query = query(account = key, returnData = true)
        val result = alloc<CFTypeRefVar>()
        val status = SecItemCopyMatching(query, result.ptr)
        if (status != errSecSuccess) return null
        val data = CFBridgingRelease(result.value) as? NSData ?: return null
        data.toUtf8String()
    }

    override fun put(key: String, value: String) {
        remove(key)
        val status = SecItemAdd(query(account = key, value = value.toNSData()), null)
        check(status == errSecSuccess) { "Keychain save failed with status $status" }
    }

    override fun remove(key: String) {
        SecItemDelete(query(account = key))
    }

    private fun query(
        account: String,
        value: NSData? = null,
        returnData: Boolean = false,
    ): CFDictionaryRef {
        val map = mutableMapOf<Any?, Any?>(
            kSecClass to kSecClassGenericPassword,
            kSecAttrService to SERVICE,
            kSecAttrAccount to account,
            kSecAttrAccessible to kSecAttrAccessibleAfterFirstUnlockThisDeviceOnly,
        )
        if (value != null) {
            map[kSecValueData] = value
        }
        if (returnData) {
            map[kSecReturnData] = true
            map[kSecMatchLimit] = kSecMatchLimitOne
        }
        @Suppress("UNCHECKED_CAST")
        return CFBridgingRetain(map) as CFDictionaryRef
    }

    private fun String.toNSData(): NSData {
        val bytes = encodeToByteArray()
        if (bytes.isEmpty()) {
            return NSData()
        }
        return bytes.usePinned { pinned ->
            NSData.create(bytes = pinned.addressOf(0), length = bytes.size.toULong())
        }
    }

    private fun NSData.toUtf8String(): String? {
        val size = length.toInt()
        if (size == 0) return ""
        val bytes = ByteArray(size)
        bytes.usePinned { pinned ->
            memcpy(pinned.addressOf(0), this.bytes, this.length)
        }
        return bytes.decodeToString()
    }

    private companion object {
        const val SERVICE = "com.example.wordpracticeapp.secure"
    }
}