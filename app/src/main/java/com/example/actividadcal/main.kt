package com.example.actividadcal

fun main() {
    val analizador = AnalizadorCalificaciones()


    for (i in 1..7) {
        print("Ingresa la calificación #$i: ")
        val input = readLine()
        val calificacion = input?.toFloatOrNull()

        if (calificacion != null && calificacion in 0.0..10.0) {
            analizador.agregarCalificacion(calificacion)
        } else {
            println("Calificación inválida. Se guardará como 0.")
            analizador.agregarCalificacion(0f)
        }
    }

    println("Promedio general: ${analizador.calcularPromedio()}")
    println("Materias aprobadas: ${analizador.contarAprobadas()}")
    println("Materias reprobadas: ${analizador.contarReprobadas()}")
    println("Calificación más alta: ${analizador.obtenerCalificacionMaxima()}")
    println("Calificación más baja: ${analizador.obtenerCalificacionMinima()}")
    }