package com.nuguju.kiosk.ui.order

import android.os.Bundle
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.adapter.FragmentStateAdapter
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator
import com.nuguju.kiosk.R
import com.nuguju.kiosk.domain.CartLine
import com.nuguju.kiosk.domain.MenuItem
import com.nuguju.kiosk.domain.OrderCart
import com.nuguju.kiosk.domain.OrderPricing
import com.nuguju.kiosk.domain.StrengthOption
import com.nuguju.kiosk.domain.TemperatureOption
import com.nuguju.kiosk.ui.OrderHost
import com.nuguju.kiosk.ui.WonFormatter
import com.nuguju.kiosk.ui.checkout.OrderSummaryDialogFragment
import com.nuguju.kiosk.ui.menu.CoffeeMenuFragment
import com.nuguju.kiosk.ui.menu.DessertMenuFragment
import com.nuguju.kiosk.ui.menu.DrinkMenuFragment
import com.nuguju.kiosk.ui.menu.TeaMenuFragment

class MainActivity : AppCompatActivity(), OrderHost {
    private val cart = OrderCart()
    private lateinit var cartAdapter: CartAdapter
    private lateinit var totalPriceView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        totalPriceView = findViewById(R.id.totalPrice)
        configureMenuPages()
        configureCart()
        configureActions()
        renderCart()
    }

    override fun cartLines(): List<CartLine> = cart.snapshot()

    override fun addToCart(
        menuItem: MenuItem,
        temperature: TemperatureOption?,
        strength: StrengthOption?
    ) {
        cart.add(menuItem, temperature, strength)
        renderCart()
    }

    override fun increaseQuantity(lineId: Long) {
        cart.increase(lineId)
        renderCart()
    }

    override fun decreaseQuantity(lineId: Long) {
        cart.decrease(lineId)
        renderCart()
    }

    override fun removeLine(lineId: Long) {
        cart.remove(lineId)
        renderCart()
    }

    override fun clearCart() {
        cart.clear()
        renderCart()
    }

    private fun configureMenuPages() {
        val pages = listOf(
            CoffeeMenuFragment(),
            DrinkMenuFragment(),
            TeaMenuFragment(),
            DessertMenuFragment()
        )
        val pager = findViewById<ViewPager2>(R.id.viewPager2)
        pager.adapter = object : FragmentStateAdapter(this) {
            override fun getItemCount(): Int = pages.size
            override fun createFragment(position: Int): Fragment = pages[position]
        }

        val tabLabels = resources.getStringArray(R.array.menu_tabs)
        TabLayoutMediator(findViewById<TabLayout>(R.id.tabLayout), pager) { tab, position ->
            tab.text = tabLabels[position]
        }.attach()
    }

    private fun configureCart() {
        cartAdapter = CartAdapter(
            onIncrease = ::increaseQuantity,
            onDecrease = ::decreaseQuantity,
            onRemove = ::removeLine
        )
        findViewById<RecyclerView>(R.id.recyclerView).apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = cartAdapter
        }
    }

    private fun configureActions() {
        findViewById<ImageButton>(R.id.goHome).setOnClickListener { finish() }
        findViewById<android.view.View>(R.id.delAllBtn).setOnClickListener {
            clearCart()
            Toast.makeText(this, R.string.cart_cleared, Toast.LENGTH_SHORT).show()
        }
        findViewById<android.view.View>(R.id.payBtn).setOnClickListener {
            if (cartLines().isEmpty()) {
                Toast.makeText(this, R.string.select_menu_first, Toast.LENGTH_SHORT).show()
            } else {
                OrderSummaryDialogFragment().show(supportFragmentManager, "order-summary")
            }
        }
    }

    private fun renderCart() {
        val lines = cart.snapshot()
        cartAdapter.submit(lines)
        totalPriceView.text = WonFormatter.format(OrderPricing.orderTotal(lines))
    }
}
