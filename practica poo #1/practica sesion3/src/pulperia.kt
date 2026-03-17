data class Producto(
    var nombre: String,
    var precio: Double,
    var cantidad: Int
)

fun main() {
    val p1 = Producto("Arroz", 20.0, 50)
    val p2 = Producto("Frijoles", 25.0, 40)
    val p3 = Producto("Azúcar", 18.0, 30)
    val p4 = Producto("Aceite", 60.0, 20)
    val p5 = Producto("Jabón", 15.0, 35)

    println(p1)
    println(p2)
    println(p3)
    println(p4)
    println(p5)
}