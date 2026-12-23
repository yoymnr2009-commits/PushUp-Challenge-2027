package com.yochanan.pushup

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class CalendarFragment : Fragment(android.R.layout.simple_list_item_1) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        (view as TextView).apply { setTextColor(0xFFFFFFFF.toInt()); textSize=20f; setPadding(32,48,32,32); text="יומן האתגר\n\nלוח השנה המלא ועריכת ימים יתווספו בשלב הבא." }
    }
}
