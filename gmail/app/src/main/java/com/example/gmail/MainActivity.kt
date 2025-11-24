package com.example.gmail

import android.os.Bundle
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var listView: ListView
    private val mailList = ArrayList<Mail>()
    private lateinit var adapter: MailAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        listView = findViewById(R.id.listView)

        initializeSampleData()

        adapter = MailAdapter(
            this,
            mailList,
            onAvatarClick = { position ->
                val mail = mailList[position]
                Toast.makeText(this, "Selected: ${mail.sender}", Toast.LENGTH_SHORT).show()

                mailList.forEach { it.isRead = true }
                mail.isRead = false
                adapter.notifyDataSetChanged()
            },
            onItemClick = { position ->
                val mail = mailList[position]
                Toast.makeText(this, "Opening: ${mail.subject}", Toast.LENGTH_SHORT).show()

                mail.isRead = true
                adapter.notifyDataSetChanged()
            }
        )

        listView.adapter = adapter
    }

    private fun initializeSampleData() {
        mailList.addAll(
            listOf(
                Mail(
                    "1",
                    "Edurila.com",
                    "E",
                    "12:34 PM",
                    "$19 Only (First 10 spots) - Bestselling...",
                    "Are you looking to Learn Web Designing...",
                    false
                ),
                Mail(
                    "2",
                    "Chris Abad",
                    "C",
                    "11:22 AM",
                    "Help make Campaign Monitor better",
                    "Let us know your thoughts! No Images...",
                    true
                ),
                Mail(
                    "3",
                    "Tuto.com",
                    "T",
                    "11:04 AM",
                    "Bh de formation gratuite et les nouvez...",
                    "Photoshop, SEO, Blender, CSS, WordPress...",
                    true
                ),
                Mail(
                    "4",
                    "support",
                    "S",
                    "10:26 AM",
                    "Société Ovh : suivi de vos services - hp...",
                    "SAS OVH - http://www.ovh.com 2 rue K...",
                    true
                ),
                Mail(
                    "5",
                    "Matt from Ionic",
                    "M",
                    "9:45 AM",
                    "The New Ionic Creator Is Here!",
                    "Announcing the all-new Creator, built...",
                    true
                )
            )
        )
    }
}