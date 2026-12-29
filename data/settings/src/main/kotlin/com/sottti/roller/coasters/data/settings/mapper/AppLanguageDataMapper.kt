package com.sottti.roller.coasters.data.settings.mapper

import androidx.core.os.LocaleListCompat
import androidx.core.os.LocaleListCompat.forLanguageTags
import androidx.core.os.LocaleListCompat.getEmptyLocaleList
import com.sottti.roller.coasters.domain.locales.localeDe
import com.sottti.roller.coasters.domain.locales.localeEs
import com.sottti.roller.coasters.domain.locales.localeFr
import com.sottti.roller.coasters.domain.locales.localeGb
import com.sottti.roller.coasters.domain.locales.localeGl
import com.sottti.roller.coasters.domain.locales.localeIt
import com.sottti.roller.coasters.domain.locales.localePt
import com.sottti.roller.coasters.domain.settings.model.language.AppLanguage
import java.util.Locale

internal fun AppLanguage.toLocaleList(): LocaleListCompat = when (this) {
    AppLanguage.EnglishGb -> forLanguageTags(localeGb.toLanguageTag())
    AppLanguage.French -> forLanguageTags(localeFr.toLanguageTag())
    AppLanguage.Galician -> forLanguageTags("${localeGl.toLanguageTag()},${localeEs.toLanguageTag()}")
    AppLanguage.German -> forLanguageTags(localeDe.toLanguageTag())
    AppLanguage.Italian -> forLanguageTags(localeIt.toLanguageTag())
    AppLanguage.PortuguesePortugal -> forLanguageTags(localePt.toLanguageTag())
    AppLanguage.SpanishSpain -> forLanguageTags(localeEs.toLanguageTag())
    AppLanguage.System -> getEmptyLocaleList()
}

internal fun Locale?.toLanguage(): AppLanguage = when (this?.toLanguageTag()) {
    localeGb.toLanguageTag() -> AppLanguage.EnglishGb
    localeFr.toLanguageTag() -> AppLanguage.French
    localeGl.toLanguageTag() -> AppLanguage.Galician
    localeDe.toLanguageTag() -> AppLanguage.German
    localeIt.toLanguageTag() -> AppLanguage.Italian
    localePt.toLanguageTag() -> AppLanguage.PortuguesePortugal
    localeEs.toLanguageTag() -> AppLanguage.SpanishSpain
    else -> AppLanguage.System
}
