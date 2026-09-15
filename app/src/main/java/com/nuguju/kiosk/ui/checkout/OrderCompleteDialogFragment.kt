package com.nuguju.kiosk.ui.checkout

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import com.nuguju.kiosk.R
import com.nuguju.kiosk.ui.common.FullScreenDialogFragment

class OrderCompleteDialogFragment : FullScreenDialogFragment() {
    private val handler = Handler(Looper.getMainLooper())
    private var secondsRemaining = AUTO_CLOSE_SECONDS

    private val tick = object : Runnable {
        override fun run() {
            val countdown = view?.findViewById<TextView>(R.id.countTime) ?: return
            countdown.text = secondsRemaining.toString()
            if (secondsRemaining == 0) {
                dismissAllowingStateLoss()
            } else {
                secondsRemaining -= 1
                handler.postDelayed(this, ONE_SECOND_MS)
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View = inflater.inflate(R.layout.dialog_order_complete, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        handler.post(tick)
    }

    override fun onDestroyView() {
        handler.removeCallbacks(tick)
        super.onDestroyView()
    }

    private companion object {
        const val AUTO_CLOSE_SECONDS = 5
        const val ONE_SECOND_MS = 1_000L
    }
}
