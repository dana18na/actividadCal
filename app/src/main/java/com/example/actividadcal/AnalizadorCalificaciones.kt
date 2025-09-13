package com.example.actividadcal

class AnalizadorCalificaciones {
    private val calificaciones = mutableListOf<Float>()

    fun agregarCalificacion(calificacion: Float) {
        calificaciones.add(calificacion)
    }

    fun calcularPromedio(): Float {
        return if (calificaciones.isNotEmpty()) {
            calificaciones.sum() / calificaciones.size
        } else {
            0f
        }
    }

    fun contarAprobadas(): Int {
        return calificaciones.count { it >= 7 }
    }

    fun contarReprobadas(): Int {
        return calificaciones.count { it < 7 }
    }

    fun obtenerCalificacionMaxima(): Float {
        return calificaciones.maxOrNull() ?: 0f
    }

    fun obtenerCalificacionMinima(): Float {
        return calificaciones.minOrNull()?:0f
        }
}