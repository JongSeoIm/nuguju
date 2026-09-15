package com.nuguju.kiosk.domain

enum class TemperatureOption(val label: String) {
    HOT("HOT"),
    ICE("ICE")
}

enum class StrengthOption(val label: String, val extraPrice: Int) {
    BASIC("기본", 0),
    LIGHT("연하게", 0),
    EXTRA_SHOT("샷 추가", 500),
    DOUBLE_SHOT("2샷 추가", 1_000)
}

enum class DiningOption {
    DINE_IN,
    TAKE_OUT
}
