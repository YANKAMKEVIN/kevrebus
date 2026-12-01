package dev.kevin.kevrebus.domain.content

import dev.kevin.kevrebus.art.Body
import dev.kevin.kevrebus.art.Farm
import dev.kevin.kevrebus.art.Home
import dev.kevin.kevrebus.art.People
import dev.kevin.kevrebus.art.Sky
import dev.kevin.kevrebus.art.Tools
import dev.kevin.kevrebus.art.Wild

/** Sixième monde : les grands proverbes, longs, avec dessins et devinettes mêlés. */
object ProverbsMasters {
    private const val FR = "Proverbe français."
    private const val LA_FONTAINE = "Jean de La Fontaine"

    val ALL =
        listOf(
            proverb(
                "En avril, ne te découvre pas d'un [fil].",
                Tools.FIL,
                meaning = "Au printemps, il peut encore faire froid : ne range pas trop vite tes habits chauds.",
                origin = "Dicton français.",
                traps = listOf("file"),
            ),
            proverb(
                "C'est en forgeant qu'on devient [forgeron].",
                Tools.FORGERON,
                meaning = "C'est en pratiquant beaucoup qu'on apprend un métier.",
                origin = FR,
            ),
            proverb(
                "[Chien] qui aboie ne mord pas.",
                Farm.CHIEN,
                meaning = "Ceux qui menacent le plus fort sont rarement les plus dangereux.",
                origin = FR,
            ),
            proverb(
                "Les [cordonniers] sont toujours les plus mal chaussés.",
                Tools.CORDONNIER,
                meaning = "On néglige souvent pour soi-même ce qu'on fait très bien pour les autres.",
                origin = FR,
            ),
            proverb(
                "C'est au bout de l'ancienne [corde] qu'on tisse la nouvelle.",
                Tools.CORDE,
                meaning = "Le neuf se construit à partir de ce que les anciens ont laissé.",
                origin = "Proverbe africain, d'origine incertaine.",
            ),
            proverb(
                "Qui veut voyager loin ménage sa [monture].",
                Farm.CHEVAL,
                meaning = "Pour aller loin, il faut économiser ses forces et ne pas s'épuiser au départ.",
                origin = "Jean Racine, « Les Plaideurs » (1668).",
                traps = listOf("cheval"),
            ),
            proverb(
                "[Mains] froides, [cœur] chaud.",
                Body.MAIN,
                Body.COEUR,
                meaning = "Quelqu'un qui paraît froid peut cacher un cœur généreux.",
                origin = FR,
            ),
            proverb(
                "L'[eau] va à la [rivière].",
                Sky.EAU,
                Sky.RIVIERE,
                meaning = "L'argent va plutôt à ceux qui en ont déjà.",
                origin = FR,
            ),
            proverb(
                "Les petits [ruisseaux] font les grandes [rivières].",
                Sky.RUISSEAU,
                Sky.RIVIERE,
                meaning = "Les petites économies, mises bout à bout, finissent par faire une fortune.",
                origin = FR,
            ),
            proverb(
                "L'[union] fait la [force].",
                People.UNION,
                Body.FORCE,
                meaning = "Ensemble, on est plus fort que seul.",
                origin = "Devise de la Belgique et d'Haïti.",
            ),
            proverb(
                "L'[argent] n'a pas d'[odeur].",
                Tools.ARGENT,
                Body.ODEUR,
                meaning = "Peu importe d'où vient l'argent : il garde la même valeur.",
                origin = "Attribué par l'historien Suétone à l'empereur Vespasien : « Pecunia non olet ».",
            ),
            proverb(
                "Qui [dort] [dîne].",
                People.DORT,
                Home.ASSIETTE,
                meaning = "Le sommeil fait oublier la faim.",
                origin = FR,
                traps = listOf("mange"),
            ),
            proverb(
                "Il ne faut pas mettre la [charrue] avant les [bœufs].",
                Tools.CHARRUE,
                Farm.BOEUF,
                meaning = "Fais les choses dans l'ordre : chaque étape vient en son temps.",
                origin = FR,
            ),
            proverb(
                "Patience et longueur de [temps] font plus que [force] ni que rage.",
                Tools.HORLOGE,
                Body.FORCE,
                meaning = "La patience réussit là où la force et la colère échouent.",
                origin = "$LA_FONTAINE, fable « Le Lion et le Rat » (1668).",
            ),
            proverb(
                "Il n'est pire [eau] que l'[eau] qui [dort].",
                Sky.EAU,
                Sky.EAU,
                People.DORT,
                meaning = "Méfie-toi des personnes calmes et silencieuses : elles cachent parfois bien leur jeu.",
                origin = FR,
            ),
            proverb(
                "Il faut [manger] pour vivre, et non pas vivre pour [manger].",
                Home.ASSIETTE,
                Home.ASSIETTE,
                meaning = "La nourriture sert à vivre ; elle ne doit pas devenir le but de la vie.",
                origin = "Molière, « L'Avare » (1668), d'après une idée prêtée à Socrate.",
            ),
            proverb(
                "Rien ne sert de [courir] ; il faut partir à [point].",
                riddle("kuRiR", Wild.COU, People.RIRE),
                riddle("pwI", Body.POING),
                meaning = "Mieux vaut partir à l'heure et avancer avec régularité que se presser au dernier moment.",
                origin = "$LA_FONTAINE, fable « Le Lièvre et la Tortue » (1668).",
                traps = listOf("cou", "poing"),
            ),
            proverb(
                "On ne fait pas d'[omelette] [sans] [casser] des [œufs].",
                Home.OMELETTE,
                riddle("sA", 100),
                riddle("kase", 'K', 'C'),
                Sky.OEUF,
                meaning = "On n'arrive à rien sans accepter quelques pertes ou quelques sacrifices.",
                origin = FR,
                traps = listOf("cent", "cassé"),
            ),
            proverb(
                "La [parole] est d'[argent], mais le [silence] est d'[or].",
                People.PAROLE,
                Tools.ARGENT,
                People.SILENCE,
                Tools.OR,
                meaning = "Bien parler est précieux, mais savoir se taire l'est encore plus.",
                origin = "Proverbe ancien, devenu célèbre au XIXe siècle.",
            ),
            proverb(
                "Tant que les [lions] n'auront pas leurs propres historiens, les histoires de chasse glorifieront toujours le [chasseur].",
                Wild.LION,
                People.CHASSEUR,
                meaning = "L'histoire est racontée par les vainqueurs : il faut aussi entendre l'autre camp.",
                origin = "Proverbe africain, rendu célèbre par l'écrivain nigérian Chinua Achebe.",
            ),
        )
}
