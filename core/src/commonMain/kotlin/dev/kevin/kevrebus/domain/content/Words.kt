package dev.kevin.kevrebus.domain.content

import dev.kevin.kevrebus.art.Body
import dev.kevin.kevrebus.art.Farm
import dev.kevin.kevrebus.art.Home
import dev.kevin.kevrebus.art.Land
import dev.kevin.kevrebus.art.People
import dev.kevin.kevrebus.art.Sky
import dev.kevin.kevrebus.art.Tools
import dev.kevin.kevrebus.art.Wild
import dev.kevin.kevrebus.domain.model.TileMode

/**
 * Les mots-rébus : on lit les dessins à voix haute et on entend un autre mot (« chat » + « pot »
 * = « chapeau »). Les tuiles pièges sont les mots dessinés eux-mêmes : c'est le son qui compte,
 * pas l'orthographe du dessin.
 */
object Words {
    /** Premier monde : les dessins parlent (tuiles en syllabes). */
    val DRAWINGS =
        listOf(
            word("Sa", "CHAT" to Farm.CHAT, traps = listOf("RAT")),
            word("Sapo", "CHA" to Farm.CHAT, "PEAU" to Home.POT, traps = listOf("CHAT", "POT")),
            word("SatN", "CHA" to Farm.CHAT, "TON" to Wild.THON, traps = listOf("CHAT", "THON")),
            word("RatN", "RA" to Farm.RAT, "TON" to Wild.THON, traps = listOf("RAT", "THON")),
            word("kaRtN", "CAR" to Tools.CAR, "TON" to Wild.THON, traps = listOf("QUAR", "THON")),
            word("batN", "BÂ" to Home.BAS, "TON" to Wild.THON, traps = listOf("BAS", "THON")),
            word("pIso", "PIN" to Land.PIN, "CEAU" to Home.SEAU, traps = listOf("SEAU", "SOT")),
            word("Rozo", "ROS" to Land.ROSE, "EAU" to Sky.EAU, traps = listOf("ROSE", "AU")),
            word("vERu", "VER" to Home.VERRE, "ROU" to Tools.ROUE, traps = listOf("VERRE", "ROUE")),
            word("suRi", "SOU" to Home.SOU, "RIS" to Home.RIZ, traps = listOf("RIZ", "SOUS")),
            word("pate", "PÂ" to Sky.PAS, "TÉ" to Home.THE, traps = listOf("PAS", "THÉ")),
            word("pjetN", "PIÉ" to Body.PIED, "TON" to Wild.THON, traps = listOf("PIED", "THON")),
            word("vERso", "VER" to Home.VERRE, "SEAU" to Home.SEAU, traps = listOf("VERRE", "CEAU")),
            word("sERvo", "CER" to Wild.CERF, "VEAU" to Farm.VEAU, traps = listOf("CERF", "VAU")),
            word("sERso", "CER" to Wild.CERF, "CEAU" to Home.SEAU, traps = listOf("CERF", "SEAU")),
            word("sERpA", "SER" to Wild.CERF, "PENT" to Farm.PAON, traps = listOf("CERF", "PAON")),
            word("balEn", "BA" to Home.BAS, "LEINE" to Home.LAINE, traps = listOf("BAS", "LAINE")),
            word("likORn", "LI" to Home.LIT, "CORNE" to Sky.CORNE, traps = listOf("LIT", "CORN")),
            word("maRN", "MAR" to Sky.MARE, "RON" to Sky.ROND, traps = listOf("MARE", "ROND")),
            word("mASo", "MANCH" to Home.MANCHE, "OT" to Sky.EAU, traps = listOf("MANCHE", "EAU")),
        )

    /** Deuxième monde : les lettres et les chiffres parlent aussi (tuiles en lettres). */
    val LETTERS =
        listOf(
            letters("bebe", "BÉ" to 'B', "BÉ" to 'B', traps = "E"),
            letters("kase", "CA" to 'K', "SSÉ" to 'C', traps = "KE"),
            letters("sede", "CÉ" to 'C', "DÉ" to 'D', traps = "E"),
            letters("aZe", "Â" to 'A', "GÉ" to 'G', traps = "AE"),
            letters("betN", "BÉ" to 'B', "TON" to Wild.THON, traps = "H"),
            letters("deli", "DÉ" to 'D', "LIT" to Home.LIT, traps = "EY"),
            letters("kafe", "CA" to 'K', "FÉ" to People.FEE, traps = "KE"),
            letters("deby", "DÉ" to 'D', "BUT" to Tools.BUT, traps = "E"),
            letters("beRE", "BÉ" to 'B', "RET" to Wild.RAIE, traps = "AÈ"),
            letters("okype", "OC" to 'O', "CU" to 'Q', "PÉ" to 'P', traps = "KQ"),
            letters("aSte", "ACHE" to 'H', "TÉ" to 'T', traps = "È"),
            letters("ide", "I" to 'I', "DÉE" to 'D', traps = "Y"),
            letters("sAte", "SAN" to 100, "TÉ" to 'T', traps = "CE"),
            letters("site", "CI" to 6, "TÉ" to 'T', traps = "SX"),
            letters("kasEt", "CA" to 'K', "SSETTE" to 7, traps = "KÈ"),
            letters("maRI", "MAR" to Sky.MARE, "IN" to 1, traps = "EU"),
            letters("bukI", "BOUQU" to Farm.BOUC, "IN" to 1, traps = "C"),
            letters("lytI", "LUT" to Tools.LUTH, "IN" to 1, traps = "H"),
            letters("obei", "O" to 'O', "BÉ" to 'B', "I" to 'I', traps = "E"),
            letters("enERve", "ÉN" to 'N', "ER" to 'R', "VÉ" to 'V', traps = "ÈA"),
        )

    private fun letters(
        sound: String,
        vararg pieces: Pair<String, Any>,
        traps: String,
    ) = word(sound, *pieces, mode = TileMode.LETTER, traps = traps.map { it.toString() })

    val ALL = DRAWINGS + LETTERS
}
