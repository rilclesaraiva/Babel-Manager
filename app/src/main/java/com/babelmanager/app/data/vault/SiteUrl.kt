package com.babelmanager.app.data.vault

import com.babelmanager.app.data.autofill.AppUri
import com.babelmanager.app.data.autofill.EntryMatcher

/**
 * Site da entrada guardado só como domínio. Links de login trazem caminho, parâmetros e tokens que mudam a cada
 * acesso, e o preenchimento só compara o domínio: `https://www.exemplo.com/login?sid=9f3#x` → `exemplo.com`.
 * Mantém o subdomínio (`accounts.google.com`), tira o `www.`, a porta e usuário/senha embutidos.
 * Entrada de app e texto que não é endereço ficam como estão. Repetir a conversão não muda nada.
 */
object SiteUrl {
    fun normalize(url: String): String {
        val t = url.trim()
        if (t.isEmpty() || AppUri.packageOf(t) != null || t.startsWith(AppUri.PREFIX, ignoreCase = true)) return url
        if (t.any { it.isWhitespace() }) return url
        val scheme = t.substringBefore("://", "").lowercase()
        if ("://" in t && scheme != "http" && scheme != "https") return url
        val host = EntryMatcher.hostOf(t)
        val looksLikeHost = host.isNotEmpty() && host.all { it.isLetterOrDigit() || it == '.' || it == '-' || it == '[' || it == ']' || it == ':' }
        return if (looksLikeHost) host else url
    }

    fun clean(entry: Entry): Entry {
        val url = normalize(entry.url)
        return if (url == entry.url) entry else entry.copy(url = url)
    }
}
