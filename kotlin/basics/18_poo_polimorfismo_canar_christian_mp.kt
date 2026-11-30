open class MascotaGeneral {
    open fun hacerSonido() {
        println("La mascota hace un sonido")
    }
}

class Perro : MascotaGeneral() {
    override fun hacerSonido() {
        println("Guau guau, quiero un hogar")
    }
}

class Gato : MascotaGeneral() {
    override fun hacerSonido() {
        println("Miau miau, quiero una familia")
    }
}

fun main() {
    val perro = Perro()
    val gato = Gato()
    perro.hacerSonido()
    gato.hacerSonido()
}
