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
    fun increaseUpdatesOnlyTheMatchingLine() {
        val cart = OrderCart()
        cart.add(menuItem("americano"), TemperatureOption.HOT, StrengthOption.BASIC)
        cart.add(menuItem("cafe-latte"), TemperatureOption.ICE, StrengthOption.LIGHT)
        val firstLineId = cart.snapshot().first().lineId

        cart.increase(firstLineId)

        assertEquals(listOf(2, 1), cart.snapshot().map(CartLine::quantity))
    }

    @Test
    fun decreaseKeepsALineWhenQuantityRemains() {
        val cart = OrderCart()
        cart.add(menuItem(), TemperatureOption.HOT, StrengthOption.BASIC)
        val lineId = cart.snapshot().single().lineId
        cart.increase(lineId)

        cart.decrease(lineId)

        assertEquals(1, cart.snapshot().single().quantity)
    }

    @Test
    fun clearRemovesEveryLine() {
        val cart = OrderCart()
        cart.add(menuItem("americano"), TemperatureOption.HOT, StrengthOption.BASIC)
        cart.add(menuItem("cafe-latte"), TemperatureOption.ICE, StrengthOption.EXTRA_SHOT)

        cart.clear()

        assertTrue(cart.snapshot().isEmpty())
    }

    @Test
    fun unknownLineOperationsLeaveTheCartUnchanged() {
        val cart = OrderCart()
        cart.add(menuItem(), TemperatureOption.ICE, StrengthOption.LIGHT)
        val before = cart.snapshot()

        cart.increase(999L)
        cart.decrease(999L)
        cart.remove(999L)

        assertEquals(before, cart.snapshot())
    }

    @Test
    fun sameMenuWithDifferentOptionsCreatesSeparateLines() {
        val cart = OrderCart()
        val item = menuItem()

        cart.add(item, TemperatureOption.HOT, StrengthOption.BASIC)
        cart.add(item, TemperatureOption.ICE, StrengthOption.EXTRA_SHOT)

        val lines = cart.snapshot()
        assertEquals(2, lines.size)
        assertEquals(TemperatureOption.HOT, lines[0].temperature)
        assertEquals(StrengthOption.BASIC, lines[0].strength)
        assertEquals(TemperatureOption.ICE, lines[1].temperature)
        assertEquals(StrengthOption.EXTRA_SHOT, lines[1].strength)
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

    private fun menuItem(id: String = "test-menu") = MenuItem(
        id = id,
        nameResource = 0,
        price = 2_000,
        imageResource = 0,
        category = MenuCategory.DESSERT,
        optionMode = OptionMode.NONE
    )
}
