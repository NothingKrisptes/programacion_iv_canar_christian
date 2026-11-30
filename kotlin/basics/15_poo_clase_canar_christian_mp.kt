class Mascota {
    var nombre = ""
    var energia = 0
}

class Cuidador(var tipo: String, var paseos: Int = 0) {
    fun pasear() {
        println("Paseando a la mascota por el parque del refugio")
    }

    fun puedeAdoptar(energia: Int = 0) {
        val actividad: Int = energia * paseos
        if (actividad > 0) {
            println("Cuidador $tipo tiene actividad suficiente para adoptar")
        } else {
            println("Cuidador $tipo no tiene actividad suficiente para adoptar")
        }
    }
}

fun main() {
    val mascota1 = Mascota()
    mascota1.nombre = "Firulais"
    val mascota2 = Mascota()
    mascota2.nombre = "Mishi"
    mascota2.energia = 60
    println("${mascota1.nombre}: ${mascota1.energia}")
    println("${mascota2.nombre}: ${mascota2.energia}")
    val cuidador1 = Cuidador("Voluntario", 5)
    val cuidador2 = Cuidador("Veterinario", 15)
    cuidador1.pasear()
    cuidador2.pasear()
    println(cuidador1.tipo)
    println(cuidador2.tipo)
    cuidador1.puedeAdoptar(4)
    cuidador2.puedeAdoptar()
}
