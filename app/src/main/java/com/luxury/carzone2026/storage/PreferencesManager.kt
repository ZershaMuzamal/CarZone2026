package com.luxury.carzone2026.storage

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.luxury.carzone2026.models.CarConfig
import com.luxury.carzone2026.models.ServiceBooking
import com.luxury.carzone2026.models.UserPreferences

class PreferencesManager(context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("CARZONE_PREFS", Context.MODE_PRIVATE)
    private val gson = Gson()

    fun saveUserPreferences(prefsModel: UserPreferences) {
        prefs.edit().putString("USER_PREFS", gson.toJson(prefsModel)).apply()
    }

    fun getUserPreferences(): UserPreferences {
        val json = prefs.getString("USER_PREFS", null) ?: return UserPreferences()
        return try { gson.fromJson(json, UserPreferences::class.java) } catch (e: Exception) { UserPreferences() }
    }

    fun saveCurrentConfiguration(config: CarConfig) {
        prefs.edit().putString("CURRENT_CONFIG", gson.toJson(config)).apply()
        saveToPurchaseHistory(config)
    }

    fun getCurrentConfiguration(): CarConfig {
        val json = prefs.getString("CURRENT_CONFIG", null) ?: return CarConfig()
        return try { gson.fromJson(json, CarConfig::class.java) } catch (e: Exception) { CarConfig() }
    }

    fun saveServiceBooking(booking: ServiceBooking) {
        val bookings = getServiceHistory().toMutableList()
        bookings.add(0, booking)
        prefs.edit().putString("SERVICE_HISTORY", gson.toJson(bookings)).apply()
    }

    fun getServiceHistory(): List<ServiceBooking> {
        val json = prefs.getString("SERVICE_HISTORY", null) ?: return emptyList()
        return try { gson.fromJson(json, Array<ServiceBooking>::class.java).toList() } catch (e: Exception) { emptyList() }
    }

    private fun saveToPurchaseHistory(config: CarConfig) {
        val history = getPurchaseHistory().toMutableList()
        history.add(0, config)
        prefs.edit().putString("PURCHASE_HISTORY", gson.toJson(history)).apply()
    }

    fun getPurchaseHistory(): List<CarConfig> = try {
        val json = prefs.getString("PURCHASE_HISTORY", null) ?: "[]"
        gson.fromJson(json, Array<CarConfig>::class.java).toList()
    } catch (e: Exception) { emptyList() }
}