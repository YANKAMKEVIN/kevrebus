package dev.kevin.kevrebus.art

/** La bibliothèque complète des pictogrammes. */
object Pictos {
    val ALL: List<Picto> by lazy { Farm.ALL + Wild.ALL + Home.ALL + Tools.ALL + Sky.ALL + Land.ALL + Body.ALL + People.ALL }

    fun byId(id: String): Picto? = ALL.firstOrNull { it.id == id }
}
