package com.yochanan.pushup

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class MoreFragment : Fragment(android.R.layout.simple_list_item_1) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        (view as TextView).apply { setTextColor(0xFFFFFFFF.toInt()); textSize=20f; setPadding(32,48,32,32); text="הגדרות\n\nהגדרות, כיול, חתימה ועדכונים יתווספו בשלבים הבאים." }
    }
}
