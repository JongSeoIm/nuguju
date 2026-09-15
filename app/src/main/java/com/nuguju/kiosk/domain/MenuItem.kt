package com.nuguju.kiosk.domain

data class MenuItem(
    val id: String,
    val nameResource: Int,
    val price: Int,
    val imageResource: Int,
    val category: MenuCategory,
    val optionMode: OptionMode
)

enum class MenuCategory {
    COFFEE,
    DRINK,
    TEA,
    DESSERT
}

enum class OptionMode {
    BEVERAGE,
    NONE
}
