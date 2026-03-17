open class Empleado(
    var nombre: String,
    var salario: Double
)

class Programador(
    nombre: String,
    salario: Double,
    var lenguaje: String
) : Empleado(nombre, salario) {

    fun mostrarInfo() {
        println("Nombre: $nombre")
        println("Salario: $salario")
        println("Lenguaje: $lenguaje")
    }
}

fun main() {
    val prog = Programador("Ana", 1200.0, "Kotlin")
    prog.mostrarInfo()
}