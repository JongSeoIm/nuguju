package com.nuguju.kiosk.ui.menu

import com.nuguju.kiosk.R

class CoffeeMenuFragment : MenuPageFragment(R.layout.fragment_coffee) {
    override val menuButtons = listOf(
        MenuButton(R.id.menu_americano, "americano"),
        MenuButton(R.id.menu_cafe_latte, "cafe_latte"),
        MenuButton(R.id.menu_cappuccino, "cappuccino"),
        MenuButton(R.id.menu_caramel_macchiato, "caramel_macchiato")
    )
}
