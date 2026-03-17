class Taxi(
    var placa: String,
    var conductor: String,
    var modelo: String
) {
    fun iniciarServicio() {
        println("Taxi $placa iniciado. Conductor: $conductor")
    }
}

fun main() {
    val t1 = Taxi("M12345", "José", "Toyota")
    val t2 = Taxi("M67890", "Mario", "Hyundai")
    val t3 = Taxi("M54321", "Luis", "Kia")

    t1.iniciarServicio()
    t2.iniciarServicio()
    t3.iniciarServicio()
}