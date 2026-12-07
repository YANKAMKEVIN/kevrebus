package dev.kevin.kevrebus.ui.theme

import androidx.compose.ui.graphics.Color
import dev.kevin.kevrebus.style.CahierPalette
import dev.kevin.kit.ui.skin.SkinPalette

/**
 * Les couleurs de l'habillage « Cahier d'écolier », tirées de [CahierPalette] (contrastes vérifiés par
 * les tests du moteur) : papier réglé, encre violette, rouge de la correction, bleu des lignes Seyès.
 * [RebusColors] reste la palette des dessins (Baba Hou, pictogrammes).
 */
object CahierColors {
    val Papier = Color(CahierPalette.PAPER)
    val Fiche = Color(CahierPalette.SHEET)
    val Encre = Color(CahierPalette.INK)
    val EncreAppuyee = Color(CahierPalette.INK_DEEP)
    val EncreClaire = Color(CahierPalette.INK_SOFT)
    val Rouge = Color(CahierPalette.RED)
    val Seyes = Color(CahierPalette.SEYES)
    val Vert = Color(CahierPalette.GREEN)
    val Surligneur = Color(CahierPalette.HIGHLIGHTER)
    val Buvard = Color(CahierPalette.BLOTTER)
    val Crayon = Color(CahierPalette.PENCIL)
    val CrayonBois = Color(CahierPalette.PENCIL_WOOD)
    val Mine = Color(CahierPalette.GRAPHITE)
    val GommeRose = Color(CahierPalette.ERASER_PINK)
    val GommeBleue = Color(CahierPalette.ERASER_BLUE)
    val Eponge = Color(CahierPalette.SPONGE)
    val EpongeTrou = Color(CahierPalette.SPONGE_HOLE)
    val Blanc = Color(CahierPalette.WHITE)
    val Voile = Color(CahierPalette.SCRIM)

    /** Ombre portée d'une feuille collée sur la page (aplat décalé, sans flou). */
    val Ombre = Color(SHADOW)

    /** Les mêmes couleurs, rangées par rôle pour le gabarit commun. */
    val Roles =
        SkinPalette(
            ground = Papier,
            onGround = Encre,
            onGroundSoft = EncreClaire,
            panel = Fiche,
            onPanel = Encre,
            onPanelSoft = EncreClaire,
            accent = Encre,
            onAccent = Fiche,
            highlight = Surligneur,
            onHighlight = Encre,
            danger = Rouge,
            onDanger = Blanc,
            scrim = Voile,
        )
}

private const val SHADOW = 0x263F2A75L
