package com.yochanan.pushup

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import java.time.LocalDate

class HomeFragment : Fragment(android.R.layout.simple_list_item_1) {
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val date = LocalDate.now()
        val store = Store(requireContext())
        (view as TextView).apply {
            setTextColor(0xFFFFFFFF.toInt())
            textSize = 20f
            setPadding(32, 48, 32, 32)
            text = "שלום, ${store.name}\n\nאתגר שכיבות סמיכה 2027\n\nהיום: ${store.count(date)} / ${Challenge.targetFor(date)}\nרצף: ${Challenge.streak(store)} ימים\nסך הכול: ${Challenge.totalDone(store)}"
        }
    }
}
