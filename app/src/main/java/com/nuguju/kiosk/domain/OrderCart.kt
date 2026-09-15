package com.nuguju.kiosk.domain

class OrderCart {
    private val lines = mutableListOf<CartLine>()
    private var nextLineId = 1L

    fun snapshot(): List<CartLine> = lines.toList()

    fun add(
        menuItem: MenuItem,
        temperature: TemperatureOption?,
        strength: StrengthOption?
    ) {
        lines += CartLine(
            lineId = nextLineId++,
            menuItem = menuItem,
            quantity = 1,
            temperature = temperature,
            strength = strength
        )
    }

    fun increase(lineId: Long) = updateQuantity(lineId, 1)

    fun decrease(lineId: Long) {
        val line = lines.firstOrNull { it.lineId == lineId } ?: return
        if (line.quantity == 1) {
            remove(lineId)
        } else {
            updateQuantity(lineId, -1)
        }
    }

    fun remove(lineId: Long) {
        lines.removeAll { it.lineId == lineId }
    }

    fun clear() {
        lines.clear()
    }

    private fun updateQuantity(lineId: Long, delta: Int) {
        val index = lines.indexOfFirst { it.lineId == lineId }
        if (index < 0) return

        val current = lines[index]
        lines[index] = current.copy(quantity = current.quantity + delta)
    }
}
