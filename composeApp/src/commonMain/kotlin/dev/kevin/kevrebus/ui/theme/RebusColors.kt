package dev.kevin.kevrebus.ui.theme

import androidx.compose.ui.graphics.Color
import dev.kevin.kevrebus.art.Ink

/**
 * Palette : fond crème de papier, encre brune, une seule couleur d'action (le bleu canard des
 * boutons). Les dessins du rébus ont leurs propres couleurs ([Ink]) ; l'état d'un morceau (faux,
 * révélé) se lit à sa couleur ET à son signe (croix, ampoule), jamais à la couleur seule.
 */
object RebusColors {
    val Cream = Color(0xFFFBF0DA)
    val CreamDeep = Color(0xFFF0DFBE)
    val CreamLine = Color(0xFFDCC49A)
    val Paper = Color(0xFFFFFBF2)
    val Ink = Color(0xFF432818)
    val InkSoft = Color(0xFF6A4B36)
    val InkFaint = Color(0x666A4B36)
    val Action = Color(0xFF0D7C74)
    val ActionLight = Color(0xFF39B3A8)
    val ActionDeep = Color(0xFF07574F)
    val Gold = Color(0xFFF6B92B)
    val GoldDeep = Color(0xFFC98207)
    val Danger = Color(0xFFC8372D)
    val Reveal = Color(0xFF7B4FB8)
    val Slot = Color(0xFFFFF7E6)
    val SlotLine = Color(0xFFA9875A)
    val TileLip = Color(0xFFD9BF92)
    val White = Color(0xFFFFFFFF)
    val Shadow = Color(0x33301808)
    val Scrim = Color(0xB82A1608)
}

/** Couleurs de Baba Hou, le hibou mascotte (les mêmes que dans `outils/icone.py`). */
object OwlColors {
    val Body = Color(0xFF8A5A3B)
    val Dark = Color(0xFF6B4129)
    val Belly = Color(0xFFE9CFA3)
    val Face = Color(0xFFF6E7C8)
}

/** Couleur Compose d'une encre des pictogrammes. */
val Ink.color: Color get() = Color(argb)
