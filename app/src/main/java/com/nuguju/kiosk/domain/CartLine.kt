package com.nuguju.kiosk.domain

data class CartLine(
    val lineId: Long,
    val menuItem: MenuItem,
    val quantity: Int,
    val temperature: TemperatureOption?,
    val strength: StrengthOption?
) {
    init {
        require(quantity > 0) { "Quantity must be greater than zero." }
    }

    val optionPrice: Int
        get() = strength?.extraPrice ?: 0
}
