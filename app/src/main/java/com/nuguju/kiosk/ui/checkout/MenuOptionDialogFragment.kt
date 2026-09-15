package com.nuguju.kiosk.ui.checkout

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RadioButton
import android.widget.TextView
import android.widget.Toast
import com.nuguju.kiosk.R
import com.nuguju.kiosk.data.MenuCatalog
import com.nuguju.kiosk.domain.OptionMode
import com.nuguju.kiosk.domain.StrengthOption
import com.nuguju.kiosk.domain.TemperatureOption
import com.nuguju.kiosk.ui.OrderHost
import com.nuguju.kiosk.ui.WonFormatter
import com.nuguju.kiosk.ui.common.FullScreenDialogFragment

class MenuOptionDialogFragment : FullScreenDialogFragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.dialog_option_menu, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val itemId = requireArguments().getString(ARG_MENU_ID).orEmpty()
        val menuItem = MenuCatalog.find(itemId) ?: run {
            dismiss()
            return
        }

        view.findViewById<ImageView>(R.id.optionMenuImg).setImageResource(menuItem.imageResource)
        view.findViewById<TextView>(R.id.optionMenuName).setText(menuItem.nameResource)
        view.findViewById<TextView>(R.id.optionMenuPrice).text = WonFormatter.format(menuItem.price)

        val temperatureButtons = mapOf(
            view.findViewById<RadioButton>(R.id.optHot) to TemperatureOption.HOT,
            view.findViewById<RadioButton>(R.id.optIce) to TemperatureOption.ICE
        )
        val strengthButtons = mapOf(
            view.findViewById<RadioButton>(R.id.basic) to StrengthOption.BASIC,
            view.findViewById<RadioButton>(R.id.light) to StrengthOption.LIGHT,
            view.findViewById<RadioButton>(R.id.addShot) to StrengthOption.EXTRA_SHOT,
            view.findViewById<RadioButton>(R.id.addTwoShot) to StrengthOption.DOUBLE_SHOT
        )
        configureExclusiveButtons(temperatureButtons.keys)
        configureExclusiveButtons(strengthButtons.keys)

        val requiresOptions = menuItem.optionMode == OptionMode.BEVERAGE
        view.findViewById<View>(R.id.optHotOrIce).visibility = visibleWhen(requiresOptions)
        view.findViewById<View>(R.id.shotOptionMenu).visibility = visibleWhen(requiresOptions)

        view.findViewById<View>(R.id.optionDel).setOnClickListener { dismiss() }
        view.findViewById<View>(R.id.optionCart).setOnClickListener {
            val temperature = temperatureButtons.entries.firstOrNull { it.key.isChecked }?.value
            val strength = strengthButtons.entries.firstOrNull { it.key.isChecked }?.value
            if (requiresOptions && (temperature == null || strength == null)) {
                Toast.makeText(requireContext(), R.string.select_options_first, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            (requireActivity() as OrderHost).addToCart(menuItem, temperature, strength)
            dismiss()
        }
    }

    private fun <T : RadioButton> configureExclusiveButtons(buttons: Collection<T>) {
        buttons.forEach { selected ->
            selected.setOnClickListener {
                buttons.forEach { it.isChecked = it === selected }
            }
        }
    }

    private fun visibleWhen(condition: Boolean): Int = if (condition) View.VISIBLE else View.GONE

    companion object {
        private const val ARG_MENU_ID = "menu-id"

        fun newInstance(menuItemId: String) = MenuOptionDialogFragment().apply {
            arguments = Bundle().apply { putString(ARG_MENU_ID, menuItemId) }
        }
    }
}
