package com.nuguju.kiosk.ui.menu

import com.nuguju.kiosk.R

class DrinkMenuFragment : MenuPageFragment(R.layout.fragment_drink) {
    override val menuButtons = listOf(
        MenuButton(R.id.menu_grapefruit_juice, "grapefruit_juice"),
        MenuButton(R.id.menu_peach_juice, "peach_juice"),
        MenuButton(R.id.menu_green_grape_juice, "green_grape_juice"),
        MenuButton(R.id.menu_plum_mojito, "plum_mojito")
    )
}
