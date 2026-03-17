class Bus(
    var numeroRuta: Int,
    var capacidad: Int,
    var conductor: String
) {
    fun iniciarRuta() {
        println("Bus ruta $numeroRuta iniciado. Conductor: $conductor")
    }
}

fun main() {
    val b1 = Bus(101, 40, "Pedro")
    val b2 = Bus(202, 35, "Luis")

    b1.iniciarRuta()
    b2.iniciarRuta()
}