class Estudiante(
    var nombre: String,
    var carnet: String,
    var carrera: String,
    var anio: Int
) {
    fun mostrarDatos() {
        println("Nombre: $nombre")
        println("Carnet: $carnet")
        println("Carrera: $carrera")
        println("Año: $anio")
        println("---------------------")
    }
}

fun main() {
    val e1 = Estudiante("Juan", "2023-001", "Ing. Sistemas", 3)
    val e2 = Estudiante("María", "2023-002", "Ing. Sistemas", 2)
    val e3 = Estudiante("Carlos", "2023-003", "Ing. Sistemas", 1)

    e1.mostrarDatos()
    e2.mostrarDatos()
    e3.mostrarDatos()
}