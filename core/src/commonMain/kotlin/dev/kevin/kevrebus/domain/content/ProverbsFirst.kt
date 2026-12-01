package dev.kevin.kevrebus.domain.content

import dev.kevin.kevrebus.art.Body
import dev.kevin.kevrebus.art.Farm
import dev.kevin.kevrebus.art.Home
import dev.kevin.kevrebus.art.Land
import dev.kevin.kevrebus.art.Sky
import dev.kevin.kevrebus.art.Tools
import dev.kevin.kevrebus.art.Wild

/** Troisième monde : les premiers proverbes, un ou deux mots cachés sous des dessins. */
object ProverbsFirst {
    private const val FR = "Proverbe français."

    val ALL =
        listOf(
            proverb(
                "Après la [pluie], le beau temps.",
                Sky.PLUIE,
                meaning = "Les moments difficiles finissent toujours par passer : le bonheur revient après le chagrin.",
                origin = FR,
            ),
            proverb(
                "La nuit, tous les [chats] sont gris.",
                Farm.CHAT,
                meaning = "Dans l'obscurité, on ne voit plus les différences entre les choses ni entre les gens.",
                origin = FR,
            ),
            proverb(
                "Petit à petit, l'[oiseau] fait son [nid].",
                Farm.OISEAU,
                Sky.NID,
                meaning = "Avec de la patience et un peu d'effort chaque jour, on finit par réussir de grandes choses.",
                origin = FR,
            ),
            proverb(
                "Quand le [chat] n'est pas là, les [souris] dansent.",
                Farm.CHAT,
                Farm.SOURIS,
                meaning = "Quand le chef s'absente, ceux qui lui obéissent en profitent pour faire ce qu'ils veulent.",
                origin = FR,
            ),
            proverb(
                "Qui vole un [œuf] vole un [bœuf].",
                Sky.OEUF,
                Farm.BOEUF,
                meaning = "Celui qui commet un petit vol finira par en commettre de grands.",
                origin = FR,
            ),
            proverb(
                "Le [chien] aboie, la [caravane] passe.",
                Farm.CHIEN,
                Wild.CARAVANE,
                meaning = "Laisse parler ceux qui critiquent : ils ne t'empêcheront pas d'avancer.",
                origin = "Proverbe d'origine arabe, repris dans tout le monde francophone.",
            ),
            proverb(
                "Une [hirondelle] ne fait pas le printemps.",
                Farm.HIRONDELLE,
                meaning = "Un seul signe ne suffit pas pour tirer une conclusion générale.",
                origin = "L'idée vient d'Aristote, dans l'Éthique à Nicomaque (IVe siècle avant notre ère).",
            ),
            proverb(
                "Loin des [yeux], loin du [cœur].",
                Body.YEUX,
                Body.COEUR,
                meaning = "Quand on ne voit plus quelqu'un pendant longtemps, on finit par moins penser à lui.",
                origin = FR,
            ),
            proverb(
                "Quand on parle du [loup], on en voit la [queue].",
                Wild.LOUP,
                Body.QUEUE,
                meaning = "Se dit quand arrive justement la personne dont on était en train de parler.",
                origin = FR,
            ),
            proverb(
                "Il n'y a pas de [rose] sans [épines].",
                Land.ROSE,
                Land.EPINES,
                meaning = "Toute belle chose a aussi ses petits défauts ou ses difficultés.",
                origin = FR,
            ),
            proverb(
                "Tout ce qui brille n'est pas [or].",
                Tools.OR,
                meaning = "Il ne faut pas se fier aux apparences : ce qui a l'air précieux ne l'est pas toujours.",
                origin = "Proverbe très ancien : l'idée se trouve déjà en latin au Moyen Âge.",
            ),
            proverb(
                "Les [chiens] ne font pas des [chats].",
                Farm.CHIEN,
                Farm.CHAT,
                meaning = "Les enfants ressemblent souvent à leurs parents, par le caractère comme par les goûts.",
                origin = FR,
            ),
            proverb(
                "À bon [chat], bon [rat].",
                Farm.CHAT,
                Farm.RAT,
                meaning = "Celui qui attaque trouve en face de lui quelqu'un capable de bien se défendre.",
                origin = FR,
            ),
            proverb(
                "Petit [poisson] deviendra grand.",
                Wild.POISSON,
                meaning = "Ce qui est petit aujourd'hui peut devenir grand avec le temps : il faut lui en laisser.",
                origin = "Jean de La Fontaine, fable « Le Petit Poisson et le Pêcheur » (1668).",
            ),
            proverb(
                "Le [chameau] ne voit pas sa bosse.",
                Wild.CHAMEAU,
                meaning = "On voit facilement les défauts des autres, mais pas les siens.",
                origin = "Proverbe que l'on dit arabe, connu du Maghreb jusqu'au Sahel.",
            ),
            proverb(
                "Quand les [éléphants] se battent, c'est l'[herbe] qui souffre.",
                Wild.ELEPHANT,
                Land.HERBE,
                meaning = "Quand les puissants se disputent, ce sont les petits qui en paient le prix.",
                origin = "Proverbe swahili, d'Afrique de l'Est.",
            ),
            proverb(
                "La [chèvre] broute là où elle est attachée.",
                Farm.CHEVRE,
                meaning = "Chacun profite de l'endroit où il se trouve, de son travail ou de sa place.",
                origin = "Proverbe d'Afrique centrale, très cité au Cameroun.",
            ),
            proverb(
                "Le [soleil] luit pour tout le monde.",
                Sky.SOLEIL,
                meaning = "Certains biens appartiennent à tous, et chacun a droit à sa part de bonheur.",
                origin = FR,
            ),
            proverb(
                "Il faut battre le [fer] pendant qu'il est chaud.",
                Tools.FER,
                meaning = "Agis au bon moment, quand l'occasion se présente, avant qu'elle ne passe.",
                origin = "Proverbe français, né à la forge : le fer se travaille quand il est rouge.",
            ),
            proverb(
                "Comme on fait son [lit], on se couche.",
                Home.LIT,
                meaning = "Ce qui t'arrive dépend de ce que tu as préparé : tu vis avec les suites de tes choix.",
                origin = FR,
            ),
        )
}
