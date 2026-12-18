package com.example.wordpracticeapp.presentation.i18n

/**
 * Portable "%d" / "%%" formatting for commonMain (no JVM [String.format] on Native).
 * Replace args first, then turn escaped "%%" into a single "%".
 */
internal fun String.formatIntArgs(vararg values: Int): String {
    var result = this
    values.forEach { value ->
        result = result.replaceFirst("%d", value.toString())
    }
    return result.replace("%%", "%")
}
