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
import platform.Foundation.NSUserDefaults
import platform.Foundation.create
import platform.Security.SecItemAdd
import platform.Security.SecItemCopyMatching
import platform.Security.SecItemDelete
import platform.Security.SecItemUpdate
import platform.Security.errSecDuplicateItem
import platform.Security.errSecItemNotFound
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

/**
 * Keychain-backed store with a durable UserDefaults mirror.
 * Dual-write keeps cold-start session restore working when Keychain is briefly
 * unavailable (before first unlock) or returns flaky SecItem statuses.
 */
@OptIn(ExperimentalForeignApi::class, BetaInteropApi::class)
internal class KeychainStringStore : SecureStringStore {
    private val defaults = NSUserDefaults.standardUserDefaults

    override fun get(key: String): String? {
        readKeychain(key)?.let { return it }
        return defaults.stringForKey(fallbackKey(key))
    }

    override fun put(key: String, value: String) {
        // Always mirror so a later Keychain read miss still restores Auth.
        defaults.setObject(value, fallbackKey(key))
        writeKeychain(key, value)
    }

    override fun remove(key: String) {
        SecItemDelete(query(account = key))
        defaults.removeObjectForKey(fallbackKey(key))
    }

    private fun readKeychain(key: String): String? = memScoped {
        val query = query(account = key, returnData = true)
        val result = alloc<CFTypeRefVar>()
        val status = SecItemCopyMatching(query, result.ptr)
        if (status != errSecSuccess) return null
        val data = CFBridgingRelease(result.value) as? NSData ?: return null
        data.toUtf8String()
    }

    private fun writeKeychain(key: String, value: String): Boolean {
        val data = value.toNSData()
        val attrs = attributes(data)
        val updateStatus = SecItemUpdate(query(account = key), attrs)
        if (updateStatus == errSecSuccess) return true
        if (updateStatus != errSecItemNotFound && updateStatus != errSecDuplicateItem) {
            SecItemDelete(query(account = key))
        }
        val addStatus = SecItemAdd(query(account = key, value = data), null)
        if (addStatus == errSecSuccess) return true
        if (addStatus == errSecDuplicateItem) {
            return SecItemUpdate(query(account = key), attrs) == errSecSuccess
        }
        return false
    }

    private fun attributes(value: NSData): CFDictionaryRef {
        @Suppress("UNCHECKED_CAST")
        return CFBridgingRetain(mapOf<Any?, Any?>(kSecValueData to value)) as CFDictionaryRef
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

    private fun fallbackKey(key: String): String = "$FALLBACK_PREFIX$key"

    private companion object {
        const val SERVICE = "com.example.wordpracticeapp.secure"
        const val FALLBACK_PREFIX = "wp.secure."
    }
}
