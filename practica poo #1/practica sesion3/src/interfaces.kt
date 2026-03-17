interface Vehiculo {
    fun mover()
}

class Camion : Vehiculo {
    override fun mover() {
        println("El camión está transportando carga")
    }
}

class Motocicleta : Vehiculo {
    override fun mover() {
        println("La motocicleta está en movimiento")
    }
}

fun main() {
    val c = Camion()
    val m = Motocicleta()

    c.mover()
    m.mover()
}