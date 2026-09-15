package com.nuguju.kiosk.ui.checkout

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.nuguju.kiosk.R
import com.nuguju.kiosk.domain.OrderPricing
import com.nuguju.kiosk.ui.OrderHost
import com.nuguju.kiosk.ui.WonFormatter
import com.nuguju.kiosk.ui.common.FullScreenDialogFragment

class OrderSummaryDialogFragment : FullScreenDialogFragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.dialog_order_summary, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val lines = (requireActivity() as OrderHost).cartLines()
        view.findViewById<RecyclerView>(R.id.recyclerViewItemResult).apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = OrderSummaryAdapter(lines)
        }
        view.findViewById<TextView>(R.id.listTotalCount).text =
            OrderPricing.itemCount(lines).toString()
        view.findViewById<TextView>(R.id.listTotalPrice).text =
            WonFormatter.format(OrderPricing.orderTotal(lines))
        view.findViewById<View>(R.id.listCancel).setOnClickListener { dismiss() }
        view.findViewById<View>(R.id.listNext).setOnClickListener {
            DiningOptionDialogFragment().show(parentFragmentManager, "dining-option")
            dismiss()
        }
    }
}
