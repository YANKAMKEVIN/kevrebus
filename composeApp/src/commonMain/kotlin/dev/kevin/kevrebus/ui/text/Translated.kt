package dev.kevin.kevrebus.ui.text

import androidx.compose.runtime.Composable
import dev.kevin.kevrebus.domain.model.Rebus
import dev.kevin.kevrebus.domain.session.Hint
import dev.kevin.kevrebus.domain.text.HintVoices
import dev.kevin.kevrebus.domain.text.gloss.Glosses
import dev.kevin.kit.ui.i18n.LocalAppLanguage

/** L'indice dans la langue du joueur ; les dessins et les sons cités restent en français. */
@Composable
fun hintText(hint: Hint.Explain): String = HintVoices.of(LocalAppLanguage.current).explain(hint)

/** Le sens d'un proverbe dans la langue du joueur (le proverbe, lui, reste en français). */
@Composable
fun meaningOf(rebus: Rebus): String = Glosses.meaning(rebus, LocalAppLanguage.current)

/** L'origine d'un proverbe dans la langue du joueur. */
@Composable
fun originOf(rebus: Rebus): String = Glosses.origin(rebus, LocalAppLanguage.current)
