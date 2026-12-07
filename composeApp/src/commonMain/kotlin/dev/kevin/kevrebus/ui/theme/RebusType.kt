package dev.kevin.kevrebus.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import dev.kevin.kevrebus.resources.Res
import dev.kevin.kevrebus.resources.nunito_bold
import dev.kevin.kevrebus.resources.nunito_extrabold
import dev.kevin.kevrebus.resources.nunito_regular
import dev.kevin.kevrebus.resources.schoolbell_regular
import dev.kevin.kit.ui.i18n.scriptAware
import org.jetbrains.compose.resources.Font

/**
 * Typographie : Schoolbell, l'écriture d'écolier au stylo-plume, pour les titres, les boutons, les
 * chiffres et les tuiles ; Nunito pour le texte courant. Schoolbell n'a qu'une graisse : jamais de
 * gras synthétique. Hors alphabet latin, la police du système prend le relais.
 */
@Immutable
data class RebusTypography(
    /** Titres d'émotion (victoire, échec) et nom du cahier sur l'étiquette. */
    val display: TextStyle,
    val title: TextStyle,
    val heading: TextStyle,
    val button: TextStyle,
    val number: TextStyle,
    val body: TextStyle,
    val bodyStrong: TextStyle,
    val label: TextStyle,
    val caption: TextStyle,
    /** Texte des tuiles et des mots du plateau (la taille est fixée par la géométrie). */
    val board: TextStyle,
)

@Composable
fun rebusTypography(): RebusTypography {
    val handLatin = FontFamily(Font(Res.font.schoolbell_regular, FontWeight.Normal))
    val sansLatin =
        FontFamily(
            Font(Res.font.nunito_regular, FontWeight.Normal),
            Font(Res.font.nunito_bold, FontWeight.Bold),
            Font(Res.font.nunito_extrabold, FontWeight.ExtraBold),
        )
    val hand = scriptAware(handLatin)
    val sans = scriptAware(sansLatin)
    val ink = CahierColors.Encre
    val soft = CahierColors.EncreClaire
    return RebusTypography(
        display = TextStyle(fontFamily = hand, fontSize = 44.sp, lineHeight = 48.sp, color = ink),
        title = TextStyle(fontFamily = hand, fontSize = 30.sp, lineHeight = 34.sp, color = ink),
        heading = TextStyle(fontFamily = hand, fontSize = 23.sp, lineHeight = 27.sp, color = ink),
        button = TextStyle(fontFamily = hand, fontSize = 26.sp, lineHeight = 28.sp, color = ink),
        number = TextStyle(fontFamily = hand, fontSize = 22.sp, lineHeight = 24.sp, color = ink),
        body = TextStyle(fontFamily = sans, fontWeight = FontWeight.Normal, fontSize = 16.sp, lineHeight = 22.sp, color = ink),
        bodyStrong = TextStyle(fontFamily = sans, fontWeight = FontWeight.ExtraBold, fontSize = 16.sp, lineHeight = 22.sp, color = ink),
        label = TextStyle(fontFamily = sans, fontWeight = FontWeight.Bold, fontSize = 13.sp, lineHeight = 16.sp, color = soft),
        caption = TextStyle(fontFamily = sans, fontWeight = FontWeight.Normal, fontSize = 12.sp, lineHeight = 15.sp, color = soft),
        board = TextStyle(fontFamily = hand, color = ink),
    )
}

val LocalRebusTypography = staticCompositionLocalOf<RebusTypography> { error("RebusTheme absent") }
