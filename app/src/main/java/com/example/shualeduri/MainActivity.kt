package com.example.shualeduri

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val viewPager = findViewById<ViewPager2>(R.id.gt_ze_view_pager)
        val tabLayout = findViewById<TabLayout>(R.id.gt_ze_tab_layout)

        viewPager.orientation = ViewPager2.ORIENTATION_VERTICAL
        viewPager.adapter = WealthPagerAdapter(this)

        val tabTitles = arrayOf("Input", "Analytics", "Profile")
        val tabIcons = intArrayOf(
            R.drawable.ic_tab_input,
            R.drawable.ic_tab_analytics,
            R.drawable.ic_tab_profile
        )

        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            tab.text = tabTitles[position]
            tab.setIcon(tabIcons[position])
        }.attach()
    }
}
