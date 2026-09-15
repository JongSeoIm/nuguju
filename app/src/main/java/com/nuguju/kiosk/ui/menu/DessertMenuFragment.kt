package com.nuguju.kiosk.ui.menu

import com.nuguju.kiosk.R

class DessertMenuFragment : MenuPageFragment(R.layout.fragment_dessert) {
    override val menuButtons = listOf(
        MenuButton(R.id.menu_mushroom_soup_bowl, "mushroom_soup_bowl"),
        MenuButton(R.id.menu_cream_croffle, "cream_croffle"),
        MenuButton(R.id.menu_castella, "castella"),
        MenuButton(R.id.menu_mango_bingsu, "mango_bingsu")
    )
}
