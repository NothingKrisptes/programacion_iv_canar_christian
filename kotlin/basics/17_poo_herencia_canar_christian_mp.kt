open class Animal(val nombre: String) {
    fun mostrarNombre() {
        println("Animal en adopción: $nombre")
    }
}

class PerroAdoptable(nombre: String, val energia: Int) : Animal(nombre) {
    fun mostrarEnergia() {
        println("Energia: $energia")
    }
}

fun main() {
    val perro = PerroAdoptable("Firulais", 100)
    perro.mostrarNombre()
    perro.mostrarEnergia()
}
