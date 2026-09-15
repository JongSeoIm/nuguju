package com.nuguju.kiosk.data

import com.nuguju.kiosk.R
import com.nuguju.kiosk.domain.MenuCategory
import com.nuguju.kiosk.domain.MenuItem
import com.nuguju.kiosk.domain.OptionMode

object MenuCatalog {
    private val items = listOf(
        beverage("americano", R.string.menu_americano, 1_500, R.drawable.menu_coffee_placeholder, MenuCategory.COFFEE),
        beverage("cafe_latte", R.string.menu_cafe_latte, 3_000, R.drawable.menu_coffee_placeholder, MenuCategory.COFFEE),
        beverage("cappuccino", R.string.menu_cappuccino, 3_500, R.drawable.menu_coffee_placeholder, MenuCategory.COFFEE),
        beverage("caramel_macchiato", R.string.menu_caramel_macchiato, 3_500, R.drawable.menu_coffee_placeholder, MenuCategory.COFFEE),
        beverage("grapefruit_juice", R.string.menu_grapefruit_juice, 3_500, R.drawable.menu_drink_placeholder, MenuCategory.DRINK),
        beverage("peach_juice", R.string.menu_peach_juice, 3_500, R.drawable.menu_drink_placeholder, MenuCategory.DRINK),
        beverage("green_grape_juice", R.string.menu_green_grape_juice, 3_500, R.drawable.menu_drink_placeholder, MenuCategory.DRINK),
        beverage("plum_mojito", R.string.menu_plum_mojito, 3_500, R.drawable.menu_drink_placeholder, MenuCategory.DRINK),
        beverage("chamomile", R.string.menu_chamomile, 3_500, R.drawable.menu_tea_placeholder, MenuCategory.TEA),
        beverage("yuja_hibiscus", R.string.menu_yuja_hibiscus, 3_500, R.drawable.menu_tea_placeholder, MenuCategory.TEA),
        beverage("honey_lemon_tea", R.string.menu_honey_lemon_tea, 3_500, R.drawable.menu_tea_placeholder, MenuCategory.TEA),
        beverage("grapefruit_tea", R.string.menu_grapefruit_tea, 3_500, R.drawable.menu_tea_placeholder, MenuCategory.TEA),
        dessert("mushroom_soup_bowl", R.string.menu_mushroom_soup_bowl, 3_500),
        dessert("cream_croffle", R.string.menu_cream_croffle, 4_500),
        dessert("castella", R.string.menu_castella, 4_500),
        dessert("mango_bingsu", R.string.menu_mango_bingsu, 4_500)
    )

    private val itemsById = items.associateBy(MenuItem::id)

    fun find(itemId: String): MenuItem? = itemsById[itemId]

    fun itemsIn(category: MenuCategory): List<MenuItem> = items.filter { it.category == category }

    private fun beverage(
        id: String,
        nameResource: Int,
        price: Int,
        imageResource: Int,
        category: MenuCategory
    ) = MenuItem(id, nameResource, price, imageResource, category, OptionMode.BEVERAGE)

    private fun dessert(id: String, nameResource: Int, price: Int) = MenuItem(
        id = id,
        nameResource = nameResource,
        price = price,
        imageResource = R.drawable.menu_dessert_placeholder,
        category = MenuCategory.DESSERT,
        optionMode = OptionMode.NONE
    )
}
