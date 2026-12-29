package com.sottti.roller.coasters.presentation.format.mapper

import com.sottti.roller.coasters.domain.locales.localeDe
import com.sottti.roller.coasters.domain.locales.localeEs
import com.sottti.roller.coasters.domain.locales.localeFr
import com.sottti.roller.coasters.domain.locales.localeGb
import com.sottti.roller.coasters.domain.locales.localeGl
import com.sottti.roller.coasters.domain.locales.localeIt
import com.sottti.roller.coasters.domain.locales.localePt
import com.sottti.roller.coasters.domain.settings.model.language.AppLanguage
import java.util.Locale

internal fun AppLanguage.toLocale(systemLocale: Locale): Locale =
    when (this) {
        AppLanguage.EnglishGb -> localeGb
        AppLanguage.French -> localeFr
        AppLanguage.Galician -> localeGl
        AppLanguage.German -> localeDe
        AppLanguage.Italian -> localeIt
        AppLanguage.PortuguesePortugal -> localePt
        AppLanguage.SpanishSpain -> localeEs
        AppLanguage.System -> systemLocale
    }
