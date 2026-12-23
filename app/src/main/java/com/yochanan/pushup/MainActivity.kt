package com.yochanan.pushup

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val nav = findViewById<BottomNavigationView>(R.id.bottomNav)
        nav.menu.clear()
        nav.inflateMenu(R.menu.bottom_nav)
        if (savedInstanceState == null) show(HomeFragment())
        nav.setOnItemSelectedListener { item ->
            val fragment = when (item.itemId) {
                R.id.nav_workout -> WorkoutFragment()
                R.id.nav_calendar -> CalendarFragment()
                R.id.nav_more -> MoreFragment()
                else -> HomeFragment()
            }
            show(fragment)
            true
        }
    }
    private fun show(fragment: Fragment) {
        supportFragmentManager.beginTransaction().replace(R.id.content, fragment).commit()
    }
}
