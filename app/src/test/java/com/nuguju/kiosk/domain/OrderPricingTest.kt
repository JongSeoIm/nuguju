package com.nuguju.kiosk.domain

import org.junit.Assert.assertEquals
import org.junit.Test

class OrderPricingTest {
    @Test
    fun lineTotalIncludesOptionsAndQuantity() {
        val line = cartLine(price = 3_000, quantity = 2, optionPrice = 500)

        assertEquals(7_000, OrderPricing.lineTotal(line))
    }

    @Test
    fun orderTotalAddsEveryLine() {
        val lines = listOf(
            cartLine(price = 1_500, quantity = 2),
            cartLine(price = 3_000, quantity = 1, optionPrice = 1_000)
        )

        assertEquals(7_000, OrderPricing.orderTotal(lines))
    }

    @Test
    fun itemCountAddsQuantities() {
        val lines = listOf(
            cartLine(price = 1_500, quantity = 2),
            cartLine(price = 3_000, quantity = 3)
        )

        assertEquals(5, OrderPricing.itemCount(lines))
    }

    @Test
    fun emptyOrderHasZeroTotals() {
        assertEquals(0, OrderPricing.orderTotal(emptyList()))
        assertEquals(0, OrderPricing.itemCount(emptyList()))
    }

    private fun cartLine(price: Int, quantity: Int, optionPrice: Int = 0): CartLine {
        val strength = StrengthOption.values().firstOrNull { it.extraPrice == optionPrice }
        return CartLine(
            lineId = 1,
            menuItem = menuItem(price),
            quantity = quantity,
            temperature = TemperatureOption.HOT,
            strength = strength
        )
    }

    private fun menuItem(price: Int) = MenuItem(
        id = "test-menu",
        nameResource = 0,
        price = price,
        imageResource = 0,
        category = MenuCategory.COFFEE,
        optionMode = OptionMode.BEVERAGE
    )
}
