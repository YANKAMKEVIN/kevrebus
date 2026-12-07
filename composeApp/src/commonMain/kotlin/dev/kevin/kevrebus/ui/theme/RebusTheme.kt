package dev.kevin.kevrebus.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import dev.kevin.kevrebus.ui.cahier.CahierSkin
import dev.kevin.kit.ui.skin.LocalGameSkin

/**
 * Thème du jeu : l'habillage « Cahier d'écolier » (papier Seyès, encre violette, rouge de la correction)
 * fourni au gabarit commun, la typographie, et Material 3 accordé pour les composants système.
 */
@Composable
fun RebusTheme(content: @Composable () -> Unit) {
    val scheme =
        lightColorScheme(
            primary = CahierColors.Encre,
            onPrimary = CahierColors.Fiche,
            secondary = CahierColors.Rouge,
            onSecondary = CahierColors.Blanc,
            background = CahierColors.Papier,
            onBackground = CahierColors.Encre,
            surface = CahierColors.Fiche,
            onSurface = CahierColors.Encre,
            surfaceVariant = CahierColors.Papier,
            onSurfaceVariant = CahierColors.EncreClaire,
            outline = CahierColors.Seyes,
            error = CahierColors.Rouge,
            onError = CahierColors.Blanc,
        )
    MaterialTheme(colorScheme = scheme) {
        CompositionLocalProvider(
            LocalRebusTypography provides rebusTypography(),
            LocalGameSkin provides CahierSkin,
            content = content,
        )
    }
}

/** Accès court aux styles du jeu : `RebusTheme.type.title`. */
object RebusTheme {
    val type: RebusTypography
        @Composable @ReadOnlyComposable
        get() = LocalRebusTypography.current
}
