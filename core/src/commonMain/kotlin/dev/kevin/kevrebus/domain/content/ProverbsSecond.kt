package dev.kevin.kevrebus.domain.content

import dev.kevin.kevrebus.art.Body
import dev.kevin.kevrebus.art.Farm
import dev.kevin.kevrebus.art.Home
import dev.kevin.kevrebus.art.Land
import dev.kevin.kevrebus.art.People
import dev.kevin.kevrebus.art.Sky
import dev.kevin.kevrebus.art.Tools
import dev.kevin.kevrebus.art.Wild

/** Quatrième monde : proverbes d'ici et d'ailleurs, deux ou trois mots cachés. */
object ProverbsSecond {
    private const val FR = "Proverbe français."

    val ALL =
        listOf(
            proverb(
                "Le [temps], c'est de l'[argent].",
                Tools.HORLOGE,
                Tools.ARGENT,
                meaning = "Le temps est précieux : le perdre, c'est perdre ce qu'on aurait pu gagner.",
                origin = "Benjamin Franklin, « Advice to a Young Tradesman » (1748) : « Time is money ».",
            ),
            proverb(
                "La [pluie] ne tombe pas sur un seul [toit].",
                Sky.PLUIE,
                Land.TOIT,
                meaning = "Le malheur touche tout le monde un jour : tu n'es pas seul à avoir des soucis.",
                origin = "Proverbe africain, souvent dit camerounais.",
            ),
            proverb(
                "Il ne faut pas mettre tous ses [œufs] dans le même [panier].",
                Sky.OEUF,
                Home.PANIER,
                meaning = "Ne mise pas tout sur une seule chose : si elle échoue, tu perds tout.",
                origin = FR,
            ),
            proverb(
                "[Œil] pour [œil], [dent] pour [dent].",
                Body.OEIL,
                Body.OEIL,
                Body.DENT,
                Body.DENT,
                meaning = "La vieille loi du talion : rendre exactement le mal qu'on a reçu.",
                origin = "La Bible, livre de l'Exode (21, 24).",
            ),
            proverb(
                "Les [paroles] s'envolent, les [écrits] restent.",
                People.PAROLE,
                Tools.ECRIT,
                meaning = "Une promesse dite s'oublie ; ce qui est écrit sert de preuve.",
                origin = "Traduction du latin « Verba volant, scripta manent ».",
            ),
            proverb(
                "Quand la [musique] change, la [danse] change aussi.",
                People.MUSIQUE,
                People.DANSE,
                meaning = "Quand les choses changent autour de toi, il faut savoir t'adapter.",
                origin = "Proverbe attribué aux Haoussas (Niger, Nigeria).",
            ),
            proverb(
                "Il faut tout un [village] pour élever un [enfant].",
                Land.VILLAGE,
                People.ENFANT,
                meaning = "Un enfant grandit grâce à tous ceux qui l'entourent, pas seulement grâce à ses parents.",
                origin = "Proverbe africain ; on ne sait pas exactement de quel peuple il vient.",
            ),
            proverb(
                "En Afrique, quand un [vieillard] meurt, c'est une [bibliothèque] qui brûle.",
                People.VIEILLARD,
                Tools.BIBLIOTHEQUE,
                meaning = "Les anciens portent un savoir transmis de bouche à oreille : il disparaît avec eux.",
                origin = "Amadou Hampâté Bâ, écrivain malien, devant l'UNESCO en 1960.",
            ),
            proverb(
                "Ce que le [vieillard] voit assis, le [jeune] ne le voit pas debout.",
                People.VIEILLARD,
                People.ENFANT,
                meaning = "L'expérience des anciens leur fait voir loin, plus loin que la force de la jeunesse.",
                origin = "Proverbe d'Afrique de l'Ouest.",
            ),
            proverb(
                "Le mensonge donne des [fleurs] mais pas de [fruits].",
                Land.FLEUR,
                Land.FRUIT,
                meaning = "Un mensonge peut sembler réussir un moment, mais il ne rapporte rien de durable.",
                origin = "Proverbe africain, d'origine incertaine.",
            ),
            proverb(
                "L'[homme] est le [remède] de l'[homme].",
                People.HOMME,
                Home.REMEDE,
                People.HOMME,
                meaning = "Les gens ont besoin les uns des autres : c'est l'entraide qui soigne.",
                origin = "Proverbe wolof (Sénégal) : « Nit nitay garabam ».",
            ),
            proverb(
                "Tous les [chemins] mènent à Rome.",
                Land.CHEMIN,
                meaning = "Il existe plusieurs façons d'arriver au même but.",
                origin = "Proverbe né au Moyen Âge, quand Rome était le centre du monde chrétien.",
            ),
            proverb(
                "À [cheval] donné, on ne regarde pas les [dents].",
                Farm.CHEVAL,
                Body.DENT,
                meaning = "On ne critique pas un cadeau : on le reçoit avec reconnaissance.",
                origin = "Déjà chez saint Jérôme, en latin, au IVe siècle.",
            ),
            proverb(
                "Ce n'est pas à un vieux [singe] qu'on apprend à faire la [grimace].",
                Wild.SINGE,
                People.GRIMACE,
                meaning = "On n'apprend pas son métier à quelqu'un qui a déjà beaucoup d'expérience.",
                origin = FR,
            ),
            proverb(
                "Les [loups] ne se mangent pas entre eux.",
                Wild.LOUP,
                meaning = "Les gens malhonnêtes d'un même groupe se protègent entre eux.",
                origin = FR,
            ),
            proverb(
                "La faim fait sortir le [loup] du [bois].",
                Wild.LOUP,
                Land.BOIS,
                meaning = "Le besoin pousse à faire des choses qu'on n'aurait jamais faites autrement.",
                origin = FR,
            ),
            proverb(
                "Il y a loin de la [coupe] aux [lèvres].",
                Home.COUPE,
                Body.BOUCHE,
                meaning = "Entre un projet et sa réussite, bien des choses peuvent encore arriver.",
                origin = "Proverbe français, venu d'un vieux dicton grec.",
            ),
            proverb(
                "La vérité sort de la [bouche] des [enfants].",
                Body.BOUCHE,
                People.ENFANT,
                meaning = "Les enfants disent les choses franchement, sans détour, et souvent avec justesse.",
                origin = FR,
            ),
            proverb(
                "Les [yeux] sont le [miroir] de l'âme.",
                Body.YEUX,
                Home.MIROIR,
                meaning = "Le regard de quelqu'un montre ce qu'il ressent vraiment.",
                origin = FR,
            ),
            proverb(
                "Le [fruit] ne tombe jamais loin de l'[arbre].",
                Land.FRUIT,
                Land.ARBRE,
                meaning = "Les enfants ressemblent à leurs parents.",
                origin = "Proverbe qu'on retrouve dans de nombreuses langues, en Afrique comme en Europe.",
            ),
        )
}
