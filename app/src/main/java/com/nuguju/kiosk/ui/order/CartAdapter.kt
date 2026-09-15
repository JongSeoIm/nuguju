package com.nuguju.kiosk.ui.order

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.nuguju.kiosk.R
import com.nuguju.kiosk.domain.CartLine
import com.nuguju.kiosk.domain.OrderPricing
import com.nuguju.kiosk.ui.WonFormatter

class CartAdapter(
    private val onIncrease: (Long) -> Unit,
    private val onDecrease: (Long) -> Unit,
    private val onRemove: (Long) -> Unit
) : ListAdapter<CartLine, CartAdapter.CartViewHolder>(CartDiff) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    fun submit(lines: List<CartLine>) {
        submitList(lines.toList())
    }

    inner class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val name: TextView = itemView.findViewById(R.id.recyMenuName)
        private val quantity: TextView = itemView.findViewById(R.id.cnt)
        private val price: TextView = itemView.findViewById(R.id.recyMenuPrice)
        private val strengthSection: View = itemView.findViewById(R.id.optionPlusMenu)
        private val strengthLabel: TextView = itemView.findViewById(R.id.optionPlusShot)
        private val strengthPrice: TextView = itemView.findViewById(R.id.optionPlusShotPrice)
        private val temperatureSection: View = itemView.findViewById(R.id.optionHotIceMenu)
        private val temperatureLabel: TextView = itemView.findViewById(R.id.optionHotIce)

        fun bind(line: CartLine) {
            name.setText(line.menuItem.nameResource)
            quantity.text = line.quantity.toString()
            price.text = WonFormatter.format(OrderPricing.lineTotal(line))

            strengthSection.visibility = if (line.strength == null) View.GONE else View.VISIBLE
            line.strength?.let {
                strengthLabel.text = it.label
                strengthPrice.text = WonFormatter.format(it.extraPrice)
            }

            temperatureSection.visibility = if (line.temperature == null) View.GONE else View.VISIBLE
            temperatureLabel.text = line.temperature?.label.orEmpty()

            itemView.findViewById<ImageButton>(R.id.plusBtn).setOnClickListener {
                onIncrease(line.lineId)
            }
            itemView.findViewById<ImageButton>(R.id.minusBtn).setOnClickListener {
                onDecrease(line.lineId)
            }
            itemView.findViewById<ImageButton>(R.id.recyMenuDel).setOnClickListener {
                onRemove(line.lineId)
            }
        }
    }

    private object CartDiff : DiffUtil.ItemCallback<CartLine>() {
        override fun areItemsTheSame(oldItem: CartLine, newItem: CartLine): Boolean =
            oldItem.lineId == newItem.lineId

        override fun areContentsTheSame(oldItem: CartLine, newItem: CartLine): Boolean =
            oldItem == newItem
    }
}
