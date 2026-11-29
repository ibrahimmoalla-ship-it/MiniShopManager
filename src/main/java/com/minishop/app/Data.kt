package com.minishop.app

import androidx.compose.runtime.*
import java.util.Locale

data class Product(val id: Int, val name: String, val desc: String, val price: Double, val emoji: String)

val products = listOf(
    Product(0, "Smartphone", "Écran OLED, 128 Go", 899.0, "📱"),
    Product(1, "Écouteurs", "Bluetooth, anti-bruit", 149.0, "🎧"),
    Product(2, "Smartwatch", "Sport et santé", 259.0, "⌚"),
    Product(3, "Chargeur", "Charge rapide 30W", 39.0, "🔌")
)

fun money(v: Double) = String.format(Locale.US, "%.2f DT", v)

class ShopState {
    val cart = mutableStateMapOf<Int, Int>()
    var user by mutableStateOf("Ibrahim")
    var recipient by mutableStateOf("Ibrahim moalla")
    var phone by mutableStateOf("20 000 000")
    var address by mutableStateOf("Rue de test, Tunis")
    val count: Int get() = cart.values.sum()
    val total: Double get() = cart.entries.sumOf { (id, q) -> products.first { it.id == id }.price * q }
    fun add(id: Int) { cart[id] = (cart[id] ?: 0) + 1 }
    fun dec(id: Int) { val q = (cart[id] ?: 0) - 1; if (q <= 0) cart.remove(id) else cart[id] = q }
}
