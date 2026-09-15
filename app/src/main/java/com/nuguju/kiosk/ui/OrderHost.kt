package com.nuguju.kiosk.ui

import com.nuguju.kiosk.domain.CartLine
import com.nuguju.kiosk.domain.MenuItem
import com.nuguju.kiosk.domain.StrengthOption
import com.nuguju.kiosk.domain.TemperatureOption

interface OrderHost {
    fun cartLines(): List<CartLine>
    fun addToCart(menuItem: MenuItem, temperature: TemperatureOption?, strength: StrengthOption?)
    fun increaseQuantity(lineId: Long)
    fun decreaseQuantity(lineId: Long)
    fun removeLine(lineId: Long)
    fun clearCart()
}
