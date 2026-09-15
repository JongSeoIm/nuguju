package com.nuguju.kiosk.ui.common

import android.view.ViewGroup
import androidx.fragment.app.DialogFragment

abstract class FullScreenDialogFragment : DialogFragment() {
    override fun onStart() {
        super.onStart()
        dialog?.window?.setLayout(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.MATCH_PARENT
        )
    }
}
