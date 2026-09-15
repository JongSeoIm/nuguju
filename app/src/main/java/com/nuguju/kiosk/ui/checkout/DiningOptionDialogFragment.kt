package com.nuguju.kiosk.ui.checkout

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.Toast
import com.nuguju.kiosk.R
import com.nuguju.kiosk.domain.DiningOption
import com.nuguju.kiosk.ui.common.FullScreenDialogFragment

class DiningOptionDialogFragment : FullScreenDialogFragment() {
    private var selection: DiningOption? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.dialog_dining_option, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val dineIn = view.findViewById<Button>(R.id.eatRight)
        val takeOut = view.findViewById<Button>(R.id.takeOut)

        dineIn.setOnClickListener {
            selection = DiningOption.DINE_IN
            renderSelection(dineIn, takeOut)
        }
        takeOut.setOnClickListener {
            selection = DiningOption.TAKE_OUT
            renderSelection(takeOut, dineIn)
        }
        view.findViewById<View>(R.id.takeCancel).setOnClickListener { dismiss() }
        view.findViewById<View>(R.id.takeNext).setOnClickListener {
            if (selection == null) {
                Toast.makeText(requireContext(), R.string.select_dining_option, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            CardPaymentDialogFragment().show(parentFragmentManager, "card-payment")
            dismiss()
        }
    }

    private fun renderSelection(selected: Button, unselected: Button) {
        selected.setBackgroundResource(R.drawable.option_border_green)
        unselected.setBackgroundResource(R.drawable.option_border_white)
    }
}
