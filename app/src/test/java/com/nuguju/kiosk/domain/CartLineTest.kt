package com.nuguju.kiosk.domain

import org.junit.Test

class CartLineTest {
    @Test(expected = IllegalArgumentException::class)
    fun quantityMustBeGreaterThanZero() {
        CartLine(
            lineId = 1L,
            menuItem = MenuItem(
                id = "test-menu",
                nameResource = 0,
                price = 2_000,
                imageResource = 0,
                category = MenuCategory.DESSERT,
                optionMode = OptionMode.NONE
            ),
            quantity = 0,
            temperature = null,
            strength = null
        )
    }
}
