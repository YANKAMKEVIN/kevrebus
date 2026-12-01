package dev.kevin.kevrebus.domain.content

import dev.kevin.kevrebus.art.Body
import dev.kevin.kevrebus.art.Farm
import dev.kevin.kevrebus.art.Home
import dev.kevin.kevrebus.art.Land
import dev.kevin.kevrebus.art.People
import dev.kevin.kevrebus.art.Sky
import dev.kevin.kevrebus.art.Tools
import dev.kevin.kevrebus.art.Wild

/**
 * Cinquième monde : les devinettes. Certains mots ne sont plus dessinés tels quels, il faut les
 * entendre (« pie » + R = « Pierre », 20 = « vingt »).
 */
object ProverbsRiddles {
    private const val FR = "Proverbe français."
    private const val LA_FONTAINE = "Jean de La Fontaine"

    val ALL =
        listOf(
            proverb(
                "Aide-toi, le [ciel] t'aidera.",
                riddle("sjEl", Tools.SCIE, 'L'),
                meaning = "Fais d'abord tout ce que tu peux toi-même avant d'attendre de l'aide.",
                origin = "$LA_FONTAINE, fable « Le Chartier embourbé » (1668).",
                traps = listOf("scie"),
            ),
            proverb(
                "Il n'y a pas de [fumée] [sans] [feu].",
                Sky.FUMEE,
                riddle("sA", 100),
                Sky.FEU,
                meaning = "Une rumeur a souvent une part de vérité : elle ne naît pas de rien.",
                origin = FR,
                traps = listOf("cent"),
            ),
            proverb(
                "[Pierre] qui roule n'amasse pas [mousse].",
                riddle("pjER", Farm.PIE, 'R'),
                Land.MOUSSE,
                meaning = "Celui qui change sans cesse de place ou de métier ne s'enrichit pas.",
                origin = "Proverbe très ancien, déjà connu en latin.",
                traps = listOf("Pie"),
            ),
            proverb(
                "Il ne faut pas vendre la [peau] de l'[ours] avant de l'avoir tué.",
                riddle("po", Home.POT),
                Wild.OURS,
                meaning = "Ne compte pas sur un gain avant de l'avoir vraiment obtenu.",
                origin = "Proverbe rendu célèbre par $LA_FONTAINE, « L'Ours et les Deux Compagnons » (1668).",
                traps = listOf("pot"),
            ),
            proverb(
                "Qui sème le [vent] récolte la [tempête].",
                riddle("vA", Tools.VAN),
                Sky.TEMPETE,
                meaning = "Celui qui provoque des disputes s'expose à des ennuis bien plus graves.",
                origin = "La Bible, livre d'Osée (8, 7).",
                traps = listOf("van"),
            ),
            proverb(
                "Les [murs] ont des [oreilles].",
                riddle("myR", Land.MURE),
                Body.OREILLE,
                meaning = "Fais attention à ce que tu dis : quelqu'un peut toujours écouter.",
                origin = FR,
                traps = listOf("mûres"),
            ),
            proverb(
                "Plus on est de [fous], plus on [rit].",
                People.FOU,
                riddle("Ri", Home.RIZ),
                meaning = "Plus on est nombreux, plus on s'amuse.",
                origin = FR,
                traps = listOf("riz"),
            ),
            proverb(
                "[Rira] bien qui [rira] le dernier.",
                riddle("RiRa", Home.RIZ, Farm.RAT),
                riddle("RiRa", Home.RIZ, Farm.RAT),
                meaning = "Ne te moque pas trop tôt : celui qui gagne à la fin n'est pas toujours celui qu'on croit.",
                origin = FR,
                traps = listOf("rat"),
            ),
            proverb(
                "Qui [aime] bien châtie bien.",
                riddle("Em", 'M'),
                meaning = "Quand on aime quelqu'un, on ose aussi le reprendre pour l'aider à grandir.",
                origin = "Proverbe français, inspiré du livre biblique des Proverbes.",
                traps = listOf("M"),
            ),
            proverb(
                "[Vingt] fois sur le métier remettez votre ouvrage.",
                riddle("vI", 20),
                meaning = "Pour bien faire, il faut reprendre son travail encore et encore.",
                origin = "Nicolas Boileau, « L'Art poétique » (1674).",
                traps = listOf("vin"),
            ),
            proverb(
                "Il faut tourner [sept] fois sa [langue] dans sa [bouche] avant de parler.",
                riddle("sEt", 7),
                Body.LANGUE,
                Body.BOUCHE,
                meaning = "Réfléchis bien avant de parler, pour ne pas dire de bêtise.",
                origin = FR,
                traps = listOf("cette"),
            ),
            proverb(
                "Un tiens vaut mieux que [deux] tu l'auras.",
                riddle("d2", 2),
                meaning = "Mieux vaut un bien qu'on a vraiment que deux qu'on espère seulement.",
                origin = "Proverbe repris par $LA_FONTAINE dans « Le Petit Poisson et le Pêcheur » (1668).",
                traps = listOf("de"),
            ),
            proverb(
                "Rome ne s'est pas faite en [un] [jour].",
                riddle("I", 1),
                Sky.SOLEIL,
                meaning = "Les grandes choses demandent du temps et de la patience.",
                origin = "Proverbe né au Moyen Âge.",
                traps = listOf("soleil"),
            ),
            proverb(
                "La raison du plus [fort] est toujours la meilleure.",
                Tools.FORT,
                meaning = "Le plus fort impose souvent sa loi, même quand il a tort. La fable le dénonce.",
                origin = "$LA_FONTAINE, fable « Le Loup et l'Agneau » (1668).",
                traps = listOf("for"),
            ),
            proverb(
                "Il ne faut pas manger son [pain] blanc le premier.",
                riddle("pI", Land.PIN),
                meaning = "Ne profite pas de tout le meilleur au début : garde des forces pour la suite.",
                origin = FR,
                traps = listOf("pin"),
            ),
            proverb(
                "Tant va la [cruche] à l'[eau] qu'à la fin [elle] se casse.",
                Home.CRUCHE,
                Sky.EAU,
                riddle("El", 'L'),
                meaning = "À force de prendre le même risque, on finit par en payer le prix.",
                origin = FR,
                traps = listOf("L"),
            ),
            proverb(
                "Le [bois] a beau séjourner dans l'[eau], il ne deviendra jamais [crocodile].",
                Land.BOIS,
                Sky.EAU,
                Wild.CROCODILE,
                meaning = "On peut vivre longtemps quelque part sans changer de nature.",
                origin = "Proverbe d'Afrique de l'Ouest, souvent dit bambara (Mali).",
            ),
            proverb(
                "Il ne faut pas courir [deux] [lièvres] à la fois.",
                riddle("d2", 2),
                Wild.LIEVRE,
                meaning = "À vouloir faire deux choses en même temps, on n'en réussit aucune.",
                origin = FR,
                traps = listOf("lapins"),
            ),
            proverb(
                "Chacun voit [midi] à sa [porte].",
                Tools.HORLOGE,
                Home.PORTE,
                meaning = "Chacun juge les choses selon son propre intérêt.",
                origin = FR,
                traps = listOf("heure"),
            ),
            proverb(
                "Il ne faut pas réveiller le [chat] qui [dort].",
                Farm.CHAT,
                People.DORT,
                meaning = "N'éveille pas une vieille dispute ou un danger qui s'est calmé.",
                origin = FR,
                traps = listOf("dors"),
            ),
        )
}
