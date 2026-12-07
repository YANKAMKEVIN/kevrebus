package dev.kevin.kevrebus.ui.cahier

import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import dev.kevin.kevrebus.ui.theme.CahierColors
import dev.kevin.kit.ui.skin.ButtonSpec
import dev.kevin.kit.ui.skin.GameSkin
import dev.kevin.kit.ui.skin.IconSpec
import dev.kevin.kit.ui.skin.NoticeTone
import dev.kevin.kit.ui.skin.SkinPalette

/**
 * L'habillage « Cahier d'écolier » de Rébus et Proverbes, pièce par pièce pour le gabarit commun :
 *  - la matière : la page Seyès et sa marge rouge ([Seyes]), les fiches collées dessus ([Fiche]) ;
 *  - le bouton : une étiquette de cahier aux coins creusés ([Etiquette]), une case pour les icônes ([Case]) ;
 *  - la consigne : écrite à même la page, à l'encre du maître ([Consigne]) ;
 *  - la jauge : une règle graduée passée au surligneur ([RegleGraduee]).
 * Les pièces propres à ce jeu (l'étiquette du titre, la plume, les tampons, la trousse) sont dans ce
 * même dossier et posées directement par les écrans.
 */
object CahierSkin : GameSkin {
    override val palette: SkinPalette = CahierColors.Roles

    @Composable
    override fun Backdrop(
        modifier: Modifier,
        content: @Composable BoxScope.() -> Unit,
    ) = Seyes(modifier, content)

    @Composable
    override fun Panel(
        modifier: Modifier,
        content: @Composable ColumnScope.() -> Unit,
    ) = Fiche(modifier, content)

    @Composable
    override fun Button(
        spec: ButtonSpec,
        onClick: () -> Unit,
        modifier: Modifier,
    ) = Etiquette(spec, onClick, modifier)

    @Composable
    override fun IconButton(
        spec: IconSpec,
        onClick: () -> Unit,
        modifier: Modifier,
    ) = Case(spec, onClick, modifier)

    @Composable
    override fun Notice(
        text: String,
        tone: NoticeTone,
        icon: ImageVector?,
        modifier: Modifier,
    ) = Consigne(text, tone, icon, modifier)

    @Composable
    override fun Gauge(
        fraction: Float,
        modifier: Modifier,
    ) = RegleGraduee(fraction, modifier)
}
