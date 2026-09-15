package com.nuguju.kiosk.ui.menu

import com.nuguju.kiosk.R

class TeaMenuFragment : MenuPageFragment(R.layout.fragment_tea) {
    override val menuButtons = listOf(
        MenuButton(R.id.menu_chamomile, "chamomile"),
        MenuButton(R.id.menu_yuja_hibiscus, "yuja_hibiscus"),
        MenuButton(R.id.menu_honey_lemon_tea, "honey_lemon_tea"),
        MenuButton(R.id.menu_grapefruit_tea, "grapefruit_tea")
    )
}
