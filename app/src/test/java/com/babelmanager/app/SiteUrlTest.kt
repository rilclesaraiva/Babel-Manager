package com.babelmanager.app

import com.babelmanager.app.data.vault.SiteUrl
import org.junit.Assert.assertEquals
import org.junit.Test

class SiteUrlTest {
    @Test fun longLoginLinkBecomesDomain() {
        assertEquals(
            "accounts.google.com",
            SiteUrl.normalize("https://accounts.google.com/v3/signin/identifier?flowName=GlifWebSignIn&token=abc#x"),
        )
        assertEquals("exemplo.com", SiteUrl.normalize("https://www.exemplo.com/login?sid=9f3"))
        assertEquals("exemplo.com", SiteUrl.normalize("http://user:pw@Exemplo.com:8080/a/b"))
        assertEquals("exemplo.com", SiteUrl.normalize("exemplo.com/entrar?x=1"))
    }

    @Test fun domainIsStable() {
        assertEquals("login.exemplo.com", SiteUrl.normalize("login.exemplo.com"))
        assertEquals("exemplo.com", SiteUrl.normalize(SiteUrl.normalize("https://exemplo.com/a")))
    }

    @Test fun appsAndNonUrlsAreKept() {
        assertEquals("androidapp://com.exemplo.app", SiteUrl.normalize("androidapp://com.exemplo.app"))
        assertEquals("android://hash@com.exemplo.app/", SiteUrl.normalize("android://hash@com.exemplo.app/"))
        assertEquals("", SiteUrl.normalize(""))
        assertEquals("meu banco", SiteUrl.normalize("meu banco"))
        assertEquals("ftp://exemplo.com/x", SiteUrl.normalize("ftp://exemplo.com/x"))
    }
}
