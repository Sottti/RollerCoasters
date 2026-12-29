package com.sottti.roller.coasters.data.settings.mappers

import com.google.common.truth.Truth.assertThat
import com.sottti.roller.coasters.data.settings.mapper.toLanguage
import com.sottti.roller.coasters.data.settings.mapper.toLocaleList
import com.sottti.roller.coasters.domain.locales.localeDe
import com.sottti.roller.coasters.domain.locales.localeEs
import com.sottti.roller.coasters.domain.locales.localeFr
import com.sottti.roller.coasters.domain.locales.localeGb
import com.sottti.roller.coasters.domain.locales.localeGl
import com.sottti.roller.coasters.domain.locales.localeIt
import com.sottti.roller.coasters.domain.locales.localePt
import com.sottti.roller.coasters.domain.locales.localeUs
import com.sottti.roller.coasters.domain.settings.model.language.AppLanguage
import org.junit.Test
import java.util.Locale

internal class LocaleMapperTest {

    @Test
    fun `locale en_gb maps to english gb`() {
        val locale = localeGb
        assertThat(locale.toLanguage()).isEqualTo(AppLanguage.EnglishGb)
    }

    @Test
    fun `locale gl_es maps to galician`() {
        val locale = localeGl
        assertThat(locale.toLanguage()).isEqualTo(AppLanguage.Galician)
    }

    @Test
    fun `locale es_es maps to spanish spain`() {
        val locale = localeEs
        assertThat(locale.toLanguage()).isEqualTo(AppLanguage.SpanishSpain)
    }

    @Test
    fun `locale fr_fr maps to french`() {
        val locale = localeFr
        assertThat(locale.toLanguage()).isEqualTo(AppLanguage.French)
    }

    @Test
    fun `locale de_de maps to german`() {
        val locale = localeDe
        assertThat(locale.toLanguage()).isEqualTo(AppLanguage.German)
    }

    @Test
    fun `locale it_it maps to italian`() {
        val locale = localeIt
        assertThat(locale.toLanguage()).isEqualTo(AppLanguage.Italian)
    }

    @Test
    fun `locale pt_pt maps to portuguese portugal`() {
        val locale = localePt
        assertThat(locale.toLanguage()).isEqualTo(AppLanguage.PortuguesePortugal)
    }

    @Test
    fun `unknown locale maps to system language`() {
        val locale = localeUs
        assertThat(locale.toLanguage()).isEqualTo(AppLanguage.System)
    }

    @Test
    fun `null locale maps to system language`() {
        val locale: Locale? = null
        assertThat(locale.toLanguage()).isEqualTo(AppLanguage.System)
    }

    @Test
    fun `english gb maps to locale list en_gb`() {
        val localeList = AppLanguage.EnglishGb.toLocaleList()
        assertThat(localeList.toLanguageTags()).isEqualTo(localeGb.toLanguageTag())
    }

    @Test
    fun `galician maps to locale list gl_es and es_es`() {
        val localeList = AppLanguage.Galician.toLocaleList()
        assertThat(localeList.toLanguageTags()).isEqualTo("${localeGl.toLanguageTag()},${localeEs.toLanguageTag()}")
    }

    @Test
    fun `spanish spain maps to locale list es_es`() {
        val localeList = AppLanguage.SpanishSpain.toLocaleList()
        assertThat(localeList.toLanguageTags()).isEqualTo(localeEs.toLanguageTag())
    }

    @Test
    fun `french maps to locale list fr_fr`() {
        val localeList = AppLanguage.French.toLocaleList()
        assertThat(localeList.toLanguageTags()).isEqualTo(localeFr.toLanguageTag())
    }

    @Test
    fun `german maps to locale list de_de`() {
        val localeList = AppLanguage.German.toLocaleList()
        assertThat(localeList.toLanguageTags()).isEqualTo(localeDe.toLanguageTag())
    }

    @Test
    fun `italian maps to locale list it_it`() {
        val localeList = AppLanguage.Italian.toLocaleList()
        assertThat(localeList.toLanguageTags()).isEqualTo(localeIt.toLanguageTag())
    }

    @Test
    fun `portuguese portugal maps to locale list pt_pt`() {
        val localeList = AppLanguage.PortuguesePortugal.toLocaleList()
        assertThat(localeList.toLanguageTags()).isEqualTo(localePt.toLanguageTag())
    }

    @Test
    fun `system language maps to empty locale list`() {
        val localeList = AppLanguage.System.toLocaleList()
        assertThat(localeList.toLanguageTags()).isEqualTo("")
    }
}
