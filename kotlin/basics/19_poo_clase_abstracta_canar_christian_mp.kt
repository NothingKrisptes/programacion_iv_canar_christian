abstract class ProcesoAdopcion {
    abstract fun iniciar()
}

class AdopcionPerro : ProcesoAdopcion() {
    override fun iniciar() {
        println("Iniciando adopción de perro")
    }
}

class AdopcionGato : ProcesoAdopcion() {
    override fun iniciar() {
        println("Iniciando adopción de gato")
    }
}

fun main() {
    val adopcionPerro = AdopcionPerro()
    adopcionPerro.iniciar()
    val adopcionGato = AdopcionGato()
    adopcionGato.iniciar()
    // error: cannot create an instance of an abstract class
    // val proceso = ProcesoAdopcion()
}
