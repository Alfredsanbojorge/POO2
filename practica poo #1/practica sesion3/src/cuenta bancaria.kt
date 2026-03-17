class CuentaBancaria(
    private var numeroCuenta: String,
    private var saldo: Double
) {

    fun depositar(monto: Double) {
        saldo += monto
    }

    fun retirar(monto: Double) {
        if (monto <= saldo) {
            saldo -= monto
        } else {
            println("Saldo insuficiente")
        }
    }

    fun consultarSaldo() {
        println("Saldo actual: $saldo")
    }
}

fun main() {
    val cuenta = CuentaBancaria("001-123", 500.0)

    cuenta.depositar(200.0)
    cuenta.retirar(100.0)
    cuenta.consultarSaldo()
}