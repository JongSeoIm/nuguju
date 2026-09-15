package com.nuguju.kiosk.ui.menu

import android.os.Bundle
import android.view.View
import androidx.annotation.IdRes
import androidx.annotation.LayoutRes
import androidx.fragment.app.Fragment
import com.nuguju.kiosk.data.MenuCatalog
import com.nuguju.kiosk.ui.checkout.MenuOptionDialogFragment

abstract class MenuPageFragment(@LayoutRes layoutResource: Int) : Fragment(layoutResource) {
    protected abstract val menuButtons: List<MenuButton>

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        menuButtons.forEach { button ->
            view.findViewById<View>(button.viewId).setOnClickListener {
                val item = MenuCatalog.find(button.menuItemId) ?: return@setOnClickListener
                MenuOptionDialogFragment.newInstance(item.id)
                    .show(parentFragmentManager, "menu-option")
            }
        }
    }
}

data class MenuButton(@IdRes val viewId: Int, val menuItemId: String)
