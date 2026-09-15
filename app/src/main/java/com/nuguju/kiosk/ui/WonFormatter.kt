package com.nuguju.kiosk.ui

import java.text.NumberFormat
import java.util.Locale

object WonFormatter {
    fun format(value: Int): String = NumberFormat.getIntegerInstance(Locale.KOREA).format(value)
}
