data class Pedido(
    var cliente: String,
    var platillo: String,
    var precio: Double
)

fun main() {
    val p1 = Pedido("Juan", "Gallo Pinto", 80.0)
    val p2 = Pedido("María", "Carne Asada", 120.0)
    val p3 = Pedido("Pedro", "Tacos", 90.0)

    println(p1)
    println(p2)
    println(p3)
}