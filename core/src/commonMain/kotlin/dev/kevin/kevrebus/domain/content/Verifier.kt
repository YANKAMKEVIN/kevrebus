package dev.kevin.kevrebus.domain.content

import dev.kevin.kevrebus.domain.model.Glyph
import dev.kevin.kevrebus.domain.model.Puzzle
import dev.kevin.kevrebus.domain.model.Rebus
import dev.kevin.kevrebus.domain.model.RebusKind
import dev.kevin.kevrebus.domain.model.slots
import dev.kevin.kevrebus.domain.rules.Phonetics

/**
 * Vérifie un rébus et sa donne : les dessins disent bien la réponse, chaque lettre et chaque nombre
 * se lit, un proverbe a son sens et son origine, et les tuiles permettent d'écrire la réponse.
 * Renvoie la liste des problèmes (vide si tout va bien).
 */
object Verifier {
    fun check(rebus: Rebus): List<String> {
        val problems = ArrayList<String>()
        val name = rebus.answer
        rebus.parts.flatMap { it.glyphs }.forEach { g ->
            if (Phonetics.readings(g).isEmpty()) problems += "$name : on ne sait pas lire $g"
        }
        if (rebus.hiddenParts.isEmpty()) problems += "$name : rien à deviner"
        when (rebus.kind) {
            RebusKind.WORD -> {
                val all = rebus.parts.flatMap { it.glyphs }
                if (!Phonetics.matches(all, rebus.sound)) problems += "$name : les dessins ne font pas entendre « ${rebus.sound} »"
                if (rebus.parts.any { !it.hidden }) problems += "$name : un mot-rébus est tout caché"
            }
            RebusKind.PROVERB -> {
                rebus.hiddenParts.forEach { i -> problems += part(rebus, i) }
                if (rebus.meaning.isBlank() || rebus.origin.isBlank()) problems += "$name : sens ou origine manquant"
                if (!rebus.origin.endsWith('.') || !rebus.meaning.endsWith('.')) problems += "$name : phrase non terminée"
            }
        }
        val answers = rebus.slots().map { it.text }
        rebus.traps.filter { it in answers }.forEach { problems += "$name : le piège « $it » est une bonne réponse" }
        return problems
    }

    private fun part(
        rebus: Rebus,
        i: Int,
    ): List<String> {
        val p = rebus.parts[i]
        val ok =
            if (p.sound.isNotEmpty()) {
                Phonetics.matches(p.glyphs, p.sound)
            } else {
                p.glyphs.size == 1 && (p.glyphs[0] as? Glyph.Drawing)?.picto?.words?.contains(p.text) == true
            }
        return if (ok) emptyList() else listOf("${rebus.answer} : « ${p.text} » ne se lit pas dans ses dessins")
    }

    /** La donne contient de quoi écrire la réponse (chaque texte autant de fois qu'il le faut). */
    fun check(puzzle: Puzzle): List<String> {
        val need =
            puzzle.rebus
                .slots()
                .groupingBy { it.text }
                .eachCount()
        val have = puzzle.tiles.groupingBy { it.text }.eachCount()
        val missing = need.filter { (text, n) -> (have[text] ?: 0) < n }.keys
        val ids = puzzle.tiles.map { it.id } == puzzle.tiles.indices.toList()
        return missing.map { "${puzzle.rebus.answer} : il manque la tuile « $it »" } +
            if (ids) emptyList() else listOf("${puzzle.rebus.answer} : tuiles mal numérotées")
    }
}
