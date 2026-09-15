package com.nuguju.kiosk.ui.checkout

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.nuguju.kiosk.R
import com.nuguju.kiosk.domain.CartLine
import com.nuguju.kiosk.domain.OrderPricing
import com.nuguju.kiosk.ui.WonFormatter

class OrderSummaryAdapter(
    private val lines: List<CartLine>
) : RecyclerView.Adapter<OrderSummaryAdapter.SummaryViewHolder>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SummaryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_order_summary, parent, false)
        return SummaryViewHolder(view)
    }

    override fun getItemCount(): Int = lines.size

    override fun onBindViewHolder(holder: SummaryViewHolder, position: Int) {
        holder.bind(lines[position])
    }

    class SummaryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        fun bind(line: CartLine) {
            itemView.findViewById<TextView>(R.id.recyMenuNameList)
                .setText(line.menuItem.nameResource)
            itemView.findViewById<TextView>(R.id.cntList).text = line.quantity.toString()
            itemView.findViewById<TextView>(R.id.recyMenuPriceList).text =
                WonFormatter.format(OrderPricing.lineTotal(line))

            val strengthSection = itemView.findViewById<View>(R.id.totalRecyShotLinear)
            strengthSection.visibility = if (line.strength == null) View.GONE else View.VISIBLE
            line.strength?.let {
                itemView.findViewById<TextView>(R.id.optionPlusShotList).text = it.label
                itemView.findViewById<TextView>(R.id.optionPlusShotPriceList).text =
                    WonFormatter.format(it.extraPrice)
            }

            val temperatureSection = itemView.findViewById<View>(R.id.totalRecyHotIceLinear)
            temperatureSection.visibility = if (line.temperature == null) View.GONE else View.VISIBLE
            itemView.findViewById<TextView>(R.id.optionHotIceMenuText).text =
                line.temperature?.label.orEmpty()
        }
    }
}
