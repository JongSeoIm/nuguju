package com.nuguju.kiosk.domain

object OrderPricing {
    fun lineTotal(line: CartLine): Int =
        (line.menuItem.price + line.optionPrice) * line.quantity

    fun orderTotal(lines: List<CartLine>): Int = lines.sumOf(::lineTotal)

    fun itemCount(lines: List<CartLine>): Int = lines.sumOf(CartLine::quantity)
}
