package com.luxury.carzone2026.models

import java.util.UUID

data class CarConfig(
    val id: String = UUID.randomUUID().toString(),
    val brand: String = "APEX",
    val colorName: String = "Neon Cyan",
    val colorHex: String = "#00F3FF",
    val bodyStyle: String = "Hyper-Coupe",
    val price: Double = 2450000.0,
    val timestamp: Long = System.currentTimeMillis()
) {
    // FIXED: Generates the exact matching string required for your drawable resource lookup
    fun getDrawableResourceName(): String {
        val mappedBrand = when (brand.uppercase()) {
            "APEX" -> "ferrari"
            "KRONOS" -> "bmw"
            "SPECTRA" -> "tesla"
            else -> "ferrari"
        }
        val mappedColor = when (colorName) {
            "Neon Cyan", "Cyber Pink" -> "red" // Mapping bright accents cleanly to high-fidelity colors
            "Gold Fusion" -> "black"
            "Plasma Purple" -> "white"
            else -> "black"
        }
        val mappedStyle = when (bodyStyle) {
            "Hyper-Coupe" -> "sport"
            "Aero-Chassis" -> "luxury"
            "EM-Cruiser" -> "suv"
            else -> "sport"
        }
        return "${mappedBrand}_${mappedColor}_${mappedStyle}"
    }
}

data class ServiceBooking(
    val id: String = UUID.randomUUID().toString(),
    val serviceType: String = "Quantum Engine Sync",
    val date: String = "2026-06-12",
    val slot: String = "14:00 SPECTRA",
    val cost: Double = 4500.0,
    val timestamp: Long = System.currentTimeMillis()
)

data class UserPreferences(
    val defaultBrand: String = "APEX",
    val defaultColor: String = "Neon Cyan",
    val defaultColorHex: String = "#00F3FF",
    val defaultBodyStyle: String = "Hyper-Coupe",
    val cyberGlowEnabled: Boolean = true,
    val animationIntensity: Float = 1.0f,
    val soundEnabled: Boolean = true,
    val neuralInterfaceActive: Boolean = true
)