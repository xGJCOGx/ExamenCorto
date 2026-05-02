package com.example.combustible_gt.model

enum class TipoCombustible {
    REGULAR, DIESEL, SUPER
}

data class Combustible(
    val tipo: String,
    val galones: Int,
    val precioPorGalon: Double,
    val montoTotal: Double
)