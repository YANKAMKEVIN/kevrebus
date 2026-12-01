package dev.kevin.kevrebus.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable

/** Thème du jeu : fond crème, encre brune, bleu canard pour agir ; Material 3 pour les composants système. */
@Composable
fun RebusTheme(content: @Composable () -> Unit) {
    val scheme =
        lightColorScheme(
            primary = RebusColors.Action,
            onPrimary = RebusColors.White,
            secondary = RebusColors.Gold,
            onSecondary = RebusColors.Ink,
            background = RebusColors.Cream,
            onBackground = RebusColors.Ink,
            surface = RebusColors.Paper,
            onSurface = RebusColors.Ink,
            surfaceVariant = RebusColors.CreamDeep,
            onSurfaceVariant = RebusColors.InkSoft,
            outline = RebusColors.CreamLine,
            error = RebusColors.Danger,
        )
    MaterialTheme(colorScheme = scheme) {
        CompositionLocalProvider(LocalRebusTypography provides rebusTypography(), content = content)
    }
}

/** Accès court aux styles du jeu : `RebusTheme.type.title`. */
object RebusTheme {
    val type: RebusTypography
        @Composable @ReadOnlyComposable
        get() = LocalRebusTypography.current
}
