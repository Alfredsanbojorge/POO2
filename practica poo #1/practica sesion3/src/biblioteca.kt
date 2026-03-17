class Libro(
    var titulo: String,
    var autor: String,
    var anioPublicacion: Int
) {
    fun mostrarInformacion() {
        println("Título: $titulo")
        println("Autor: $autor")
        println("Año: $anioPublicacion")
        println("----------------")
    }
}

fun main() {
    val l1 = Libro("Clean Code", "Robert Martin", 2008)
    val l2 = Libro("Kotlin in Action", "Dmitry Jemerov", 2017)
    val l3 = Libro("Introduction to Algorithms", "Thomas Cormen", 2009)
    val l4 = Libro("Design Patterns", "Erich Gamma", 1994)

    l1.mostrarInformacion()
    l2.mostrarInformacion()
    l3.mostrarInformacion()
    l4.mostrarInformacion()
}