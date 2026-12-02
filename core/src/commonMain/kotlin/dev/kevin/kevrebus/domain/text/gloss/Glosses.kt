package dev.kevin.kevrebus.domain.text.gloss

import dev.kevin.kevrebus.domain.model.Rebus
import dev.kevin.kit.i18n.AppLanguage

/** Le sens et l'origine des proverbes dans une langue, rangés par proverbe et par origine (en français). */
class Gloss(
    val meanings: Map<String, String>,
    val origins: Map<String, String>,
)

/**
 * Sens et origine d'un proverbe dans la langue du joueur. Le proverbe reste en français (c'est le rébus) ;
 * son explication, elle, se traduit. En français, ce sont les textes du rébus lui-même.
 */
object Glosses {
    fun of(language: AppLanguage): Gloss? =
        when (language) {
            AppLanguage.FRENCH -> null
            AppLanguage.ENGLISH -> ENGLISH
            AppLanguage.MANDARIN -> MANDARIN
            AppLanguage.HINDI -> HINDI
            AppLanguage.SPANISH -> SPANISH
            AppLanguage.ARABIC -> ARABIC
            AppLanguage.BENGALI -> BENGALI
            AppLanguage.PORTUGUESE -> PORTUGUESE
            AppLanguage.RUSSIAN -> RUSSIAN
            AppLanguage.URDU -> URDU
            AppLanguage.INDONESIAN -> INDONESIAN
        }

    /** Le sens du proverbe [rebus] ; à défaut de traduction, le texte français. */
    fun meaning(
        rebus: Rebus,
        language: AppLanguage,
    ): String = of(language)?.meanings?.get(rebus.answer) ?: rebus.meaning

    /** L'origine du proverbe [rebus] ; à défaut de traduction, le texte français. */
    fun origin(
        rebus: Rebus,
        language: AppLanguage,
    ): String = of(language)?.origins?.get(rebus.origin) ?: rebus.origin
}
