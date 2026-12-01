package dev.kevin.kevrebus.ui.text

import dev.kevin.kevrebus.domain.campaign.Feature
import dev.kevin.kevrebus.resources.Res
import dev.kevin.kevrebus.resources.feature_letters
import dev.kevin.kevrebus.resources.feature_proverbs
import dev.kevin.kevrebus.resources.feature_riddles
import dev.kevin.kevrebus.resources.win_title_0
import dev.kevin.kevrebus.resources.win_title_1
import dev.kevin.kevrebus.resources.win_title_2
import dev.kevin.kevrebus.resources.win_title_3
import dev.kevin.kevrebus.resources.win_title_4
import dev.kevin.kevrebus.resources.win_title_5
import dev.kevin.kevrebus.resources.win_title_6
import dev.kevin.kevrebus.resources.win_title_7
import dev.kevin.kevrebus.resources.world_0
import dev.kevin.kevrebus.resources.world_1
import dev.kevin.kevrebus.resources.world_2
import dev.kevin.kevrebus.resources.world_3
import dev.kevin.kevrebus.resources.world_4
import dev.kevin.kevrebus.resources.world_5
import org.jetbrains.compose.resources.StringResource

/** Nom d'un monde du chemin. */
fun worldName(world: Int): StringResource =
    when (world) {
        0 -> Res.string.world_0
        1 -> Res.string.world_1
        2 -> Res.string.world_2
        3 -> Res.string.world_3
        4 -> Res.string.world_4
        else -> Res.string.world_5
    }

/** Nom d'une nouveauté du chemin. */
val Feature.label: StringResource
    get() =
        when (this) {
            Feature.LETTERS -> Res.string.feature_letters
            Feature.PROVERBS -> Res.string.feature_proverbs
            Feature.RIDDLES -> Res.string.feature_riddles
        }

/** Titres de victoire : ils tournent d'un niveau à l'autre. */
fun victoryTitle(index: Int): StringResource =
    when (index) {
        0 -> Res.string.win_title_0
        1 -> Res.string.win_title_1
        2 -> Res.string.win_title_2
        3 -> Res.string.win_title_3
        4 -> Res.string.win_title_4
        5 -> Res.string.win_title_5
        6 -> Res.string.win_title_6
        else -> Res.string.win_title_7
    }
