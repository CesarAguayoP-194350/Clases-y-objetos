/******************************************************************************
Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
/* 
PROGRAMA: "Mario Bros - Aventuras con Power Ups"
Objetivo: Replicar un sistema que use clases y objetos en Kotlin
Autor: Cesar Aguayo
Descripción: Programa interactivo basado en las aventuras de Mario,
usando clases, métodos y objetos.
*/

import kotlin.system.exitProcess

// Clase que representa los Power Ups de Mario
class PowerUp(val nombre: String, val descripcion: String, val finalDivertido: String)

// Clase que representa a Mario
class Mario {
    var nombre = "Mario"
    var powerUpActual: PowerUp? = null
    var rescates = 0
    var comidas = 0

    fun verEstado() {
        if (powerUpActual != null) {
            println("El estado actual de $nombre es: ${powerUpActual!!.nombre} y está listo para rescatar a la princesa Peach.")
        } else {
            println("$nombre está en su forma normal y necesita un Power Up para rescatar a la princesa.")
        }
    }

    fun aplicarPowerUp(powerUp: PowerUp?) {
        if (powerUp != null) {
            powerUpActual = powerUp
            println(" $nombre ha obtenido el Power Up: ${powerUp.nombre} - ${powerUp.descripcion}")
        } else {
            println("No se ha aplicado ningún Power Up.")
        }
    }

    fun rescatarPrincesa() {
        if (powerUpActual == null) {
            println("Lo siento, pero Mario no puede rescatar a la princesa sin un Power Up.")
        } else {
            rescates++
            println("${powerUpActual!!.finalDivertido}")
        }
        println("\nPresiona ENTER para volver al menú...")
        readLine()
    }

    fun comerEspagueti() {
        comidas++
        println("$nombre disfruta un buen plato de espagueti para recargar energías.")
    }
}

// Clase que representa a la Princesa
class Princesa(val nombre: String = "Peach")

// Clase que lleva las estadísticas del juego
class Estadisticas {
    var powerUpsUsados = mutableMapOf<String, Int>()
    var rescatesRealizados = 0

    fun registrarPowerUp(powerUp: PowerUp) {
        powerUpsUsados[powerUp.nombre] = powerUpsUsados.getOrDefault(powerUp.nombre, 0) + 1
    }

    fun registrarRescate() {
        rescatesRealizados++
    }

    fun mostrarEstadisticas() {
        println("ESTADÍSTICAS DE JUEGO")
        println("--------------------------------------")
        println("Power Ups usados:")
        if (powerUpsUsados.isEmpty()) {
            println(" - Ninguno aún.")
        } else {
            powerUpsUsados.forEach { (nombre, cantidad) ->
                println(" - $nombre: $cantidad veces")
            }
        }
        println("Rescates realizados: $rescatesRealizados")
        println("--------------------------------------\n")
    }
}

// Clase principal que controla el flujo del juego
class Juego {
    private val mario = Mario()
    private val princesa = Princesa()
    private val estadisticas = Estadisticas()

    private val powerUps = listOf(
        PowerUp("Hongo Grande", "Transforma a Mario en Mario Gigante.", "Mario Gigante aplasta el castillo sin querer, pero logra rescatar a Peach entre los escombros."),
        PowerUp("Flor de Fuego", "Transforma a Mario en Mario de Fuego.", "Mario lanza bolas de fuego, derrite la cerradura del castillo y libera a Peach… junto con el dragón que estaba encerrado."),
        PowerUp("Gorra Metálica", "Transforma temporalmente a Mario en Mario Metálico.", "Mario metálico camina por el fondo del río del castillo, levanta la reja con fuerza y rescata a Peach brillante."),
        PowerUp("Champiñón Boo", "Transforma a Mario en Mario Fantasma.", "Mario atraviesa las paredes del castillo, asusta a todos los Koopas y salva a Peach sin ser visto."),
        PowerUp("Fruta Elefante", "Transforma a Mario en Mario Elefante.", "Mario Elefante usa su trompa para expulsar a Bowser del castillo y rescata a Peach con estilo acuático.")
    )

    fun iniciar() {
        while (true) {
            println("\n--------------------------------------")
            println("¡Hola! Soy yo, Mario")
            println("Tengo que rescatar a la princesa Peach, pero necesito un Power Up.")
            println("¿Qué quieres hacer?")
            println("--------------------------------------")
            println("1. Ver el estado actual de Mario")
            println("2. Darle un Power Up")
            println("3. Rescatar a la Princesa")
            println("4. Ir a comer espagueti")
            println("5. Ver estadísticas")
            println("6. Cerrar el programa")
            print("Selecciona una opción: ")

            when (readLine()?.toIntOrNull()) {
                1 -> mario.verEstado()
                2 -> darPowerUp()
                3 -> {
                    mario.rescatarPrincesa()
                    if (mario.powerUpActual != null) {
                        estadisticas.registrarPowerUp(mario.powerUpActual!!)
                        estadisticas.registrarRescate()
                    }
                }
                4 -> mario.comerEspagueti()
                5 -> estadisticas.mostrarEstadisticas()
                6 -> {
                    println("¡Hasta luego! Gracias por jugar con Mario.")
                    exitProcess(0)
                }
                else -> println("Opción no válida. Intenta de nuevo.")
            }
        }
    }

    private fun darPowerUp() {
        println("\nElige un Power Up para Mario:")
        for ((i, p) in powerUps.withIndex()) {
            println("${i + 1}. ${p.nombre} - ${p.descripcion}")
        }
        println("${powerUps.size + 1}. No darle ningún Power Up")

        print("Selecciona una opción: ")
        val opcion = readLine()?.toIntOrNull()
        if (opcion in 1..powerUps.size) {
            val elegido = powerUps[opcion!! - 1]
            mario.aplicarPowerUp(elegido)
            estadisticas.registrarPowerUp(elegido)
        } else {
            mario.aplicarPowerUp(null)
        }
    }
}

// -------------------------
// FUNCIÓN PRINCIPAL
// -------------------------
fun main() {
    val juego = Juego()
    juego.iniciar()
}

/*
Explicación del funcionamiento del código

Clases principales:

PowerUp: Define los distintos Power Ups de Mario (nombre, descripción y final divertido).

Mario: Contiene el estado actual de Mario, sus métodos para ver estado, aplicar power ups, rescatar a Peach y comer.

Princesa: Representa a Peach, usada solo como referencia narrativa.

Estadisticas: Lleva el conteo de power ups usados y rescates realizados.

Juego: Es la clase controladora, contiene el menú principal, las opciones y la lógica general del juego.

Menú principal:
Se ejecuta en un bucle while (true) hasta que el usuario elija la opción “Cerrar el programa”.

Opción “Dar Power Up”:
Muestra una lista de Power Ups disponibles y aplica el seleccionado a Mario.

Opción “Rescatar a la Princesa”:
Si Mario tiene un Power Up, muestra un final divertido; si no, se muestra un mensaje de error.

Opción “Ver estadísticas”:
Muestra cuántas veces se ha usado cada Power Up y cuántos rescates se han hecho.

Uso de métodos y objetos:
Cada acción de menú ejecuta métodos específicos de las clases, demostrando encapsulación y abstracción.
*/