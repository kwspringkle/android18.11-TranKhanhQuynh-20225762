package com.example.googleplay

import android.os.Bundle
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var listViewSponsored: ListView
    private lateinit var listViewRecommended: ListView

    private val sponsoredList = ArrayList<AppItem>()
    private val recommendedList = ArrayList<AppItem>()

    private lateinit var sponsoredAdapter: AppAdapter
    private lateinit var recommendedAdapter: AppAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        listViewSponsored = findViewById(R.id.listViewSponsored)
        listViewRecommended = findViewById(R.id.listViewRecommended)

        initializeSampleData()

        sponsoredAdapter = AppAdapter(this, sponsoredList)
        recommendedAdapter = AppAdapter(this, recommendedList)

        listViewSponsored.adapter = sponsoredAdapter
        listViewRecommended.adapter = recommendedAdapter
    }

    private fun initializeSampleData() {
        // Sponsored apps
        sponsoredList.addAll(
            listOf(
                AppItem(
                    "1",
                    "Mech Assemble: Zombie Swarm",
                    listOf("Action", "Role Playing", "Roguelike", "Zombie"),
                    4.8,
                    "624 MB",
                    "sponsored"
                ),
                AppItem(
                    "2",
                    "MU: Hóng Hoà Đao",
                    listOf("Role Playing"),
                    4.8,
                    "339 MB",
                    "sponsored"
                ),
                AppItem(
                    "3",
                    "War Inc: Rising",
                    listOf("Strategy", "Tower defense"),
                    4.9,
                    "231 MB",
                    "sponsored"
                )
            )
        )

        // Recommended apps
        recommendedList.addAll(
            listOf(
                AppItem(
                    "4",
                    "Sumo Games",
                    listOf("Action", "Casual"),
                    4.5,
                    "156 MB",
                    "recommended"
                ),
                AppItem(
                    "5",
                    "Claude by Apps",
                    listOf("Productivity", "AI"),
                    4.7,
                    "89 MB",
                    "recommended"
                ),
                AppItem(
                    "6",
                    "DramaBox - Search Books",
                    listOf("Entertainment", "Books"),
                    4.6,
                    "203 MB",
                    "recommended"
                )
            )
        )
    }
}