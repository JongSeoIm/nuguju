package com.nuguju.kiosk.ui.checkout

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import com.nuguju.kiosk.R
import com.nuguju.kiosk.domain.OrderPricing
import com.nuguju.kiosk.ui.OrderHost
import com.nuguju.kiosk.ui.WonFormatter
import com.nuguju.kiosk.ui.common.FullScreenDialogFragment

class CardPaymentDialogFragment : FullScreenDialogFragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.dialog_card_payment, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val host = requireActivity() as OrderHost
        val total = OrderPricing.orderTotal(host.cartLines())
        view.findViewById<TextView>(R.id.totalPriceDialog).text = WonFormatter.format(total)
        view.findViewById<View>(R.id.cancelBtn).setOnClickListener { dismiss() }
        view.findViewById<View>(R.id.approveBtn).setOnClickListener {
            host.clearCart()
            OrderCompleteDialogFragment().show(parentFragmentManager, "order-complete")
            dismiss()
        }
    }
}
