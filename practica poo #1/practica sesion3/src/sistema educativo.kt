open class Persona(
    var nombre: String,
    var edad: Int
)

class Docente(
    nombre: String,
    edad: Int,
    var especialidad: String
) : Persona(nombre, edad)

class Estudiante2(
    nombre: String,
    edad: Int,
    var carrera: String
) : Persona(nombre, edad)

fun main() {
    val d = Docente("Carlos", 40, "Programación")
    val e = Estudiante2("Ana", 20, "Ing. Sistemas")

    println("${d.nombre} - ${d.especialidad}")
    println("${e.nombre} - ${e.carrera}")
}