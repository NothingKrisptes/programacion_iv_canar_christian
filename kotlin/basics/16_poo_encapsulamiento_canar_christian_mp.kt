class MascotaEncapsulada {
    private var energia = 100

    fun alimentar(cantidad: Int) {
        if (cantidad > 0) {
            energia += cantidad
        } else {
            println("Cantidad no válida")
        }
    }

    fun mostrarEnergia() {
        println("Energia: $energia")
    }

    fun asignarEnergia(cantidad: Int) {
        if (cantidad in 0..1000) {
            energia = cantidad
        } else {
            println("Energía no válida")
        }
    }
}

fun main() {
    val firulais = MascotaEncapsulada()
    firulais.alimentar(50)
    firulais.mostrarEnergia()
    firulais.asignarEnergia(500)
    firulais.mostrarEnergia()
    firulais.asignarEnergia(-20)
    firulais.mostrarEnergia()
}
