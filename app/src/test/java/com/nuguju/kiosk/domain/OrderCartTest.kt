package com.nuguju.kiosk.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class OrderCartTest {
    @Test
    fun addCreatesAnIndependentCartLine() {
        val cart = OrderCart()

        cart.add(menuItem(), TemperatureOption.ICE, StrengthOption.EXTRA_SHOT)

        val line = cart.snapshot().single()
        assertEquals(1, line.quantity)
        assertEquals(TemperatureOption.ICE, line.temperature)
        assertEquals(StrengthOption.EXTRA_SHOT, line.strength)
    }

    @Test
    fun decreaseRemovesALineWhenQuantityReachesZero() {
        val cart = OrderCart()
        cart.add(menuItem(), null, null)
        val lineId = cart.snapshot().single().lineId

        cart.decrease(lineId)

        assertTrue(cart.snapshot().isEmpty())
    }

    @Test
    fun snapshotCannotMutateInternalState() {
        val cart = OrderCart()
        cart.add(menuItem(), null, null)
        val snapshot = cart.snapshot()

        cart.clear()

        assertEquals(1, snapshot.size)
        assertTrue(cart.snapshot().isEmpty())
    }

    private fun menuItem() = MenuItem(
        id = "test-menu",
        nameResource = 0,
        price = 2_000,
        imageResource = 0,
        category = MenuCategory.DESSERT,
        optionMode = OptionMode.NONE
    )
}
