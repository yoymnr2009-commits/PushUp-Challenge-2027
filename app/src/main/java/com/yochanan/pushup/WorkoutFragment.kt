package com.yochanan.pushup

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment

class WorkoutFragment : Fragment(android.R.layout.simple_list_item_1) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val store = Store(requireContext())
        (view as TextView).apply {
            setTextColor(0xFFFFFFFF.toInt()); textSize = 20f; setPadding(32,48,32,32)
            text = "מסך אימון\n\nמנוע המצלמה והזיהוי יתווספו בשלב הבא.\n\nספירה ידנית: הקש להוספת חזרה."
            setOnClickListener { store.add(java.time.LocalDate.now(), 1); text = "נוספה שכיבה אחת. סה״כ היום: ${store.count(java.time.LocalDate.now())}" }
        }
    }
}
