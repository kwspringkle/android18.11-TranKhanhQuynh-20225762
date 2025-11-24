package com.example.gmail

import android.app.Activity
import android.graphics.Typeface
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView

class MailAdapter(
    private val context: Activity,
    private val list: MutableList<Mail>,
    private val onAvatarClick: ((Int) -> Unit)? = null,
    private val onItemClick: ((Int) -> Unit)? = null
) : ArrayAdapter<Mail>(context, R.layout.item_mail, list) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val row = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_mail, parent, false)

        // Ánh xạ view - đảm bảo ID trùng với XML
        val tvAvatar = row.findViewById<TextView>(R.id.tvAvatar)
        val tvSender = row.findViewById<TextView>(R.id.tvSender)
        val tvTime = row.findViewById<TextView>(R.id.tvTime)
        val tvSubject = row.findViewById<TextView>(R.id.tvSubject)
        val tvPreview = row.findViewById<TextView>(R.id.tvPreview)

        val mail = list[position]

        // Set data
        tvAvatar.text = mail.senderInitial
        tvSender.text = mail.sender  // Sử dụng tvSender ở đây
        tvTime.text = mail.time
        tvSubject.text = mail.subject
        tvPreview.text = mail.preview

        // Highlight unread emails
        if (!mail.isRead) {
            tvSender.setTypeface(null, Typeface.BOLD)
            tvSubject.setTypeface(null, Typeface.BOLD)
            tvSender.setTextColor(context.getColor(android.R.color.black))
            tvSubject.setTextColor(context.getColor(android.R.color.black))
        } else {
            tvSender.setTypeface(null, Typeface.NORMAL)
            tvSubject.setTypeface(null, Typeface.NORMAL)
            tvSender.setTextColor(context.getColor(android.R.color.darker_gray))
            tvSubject.setTextColor(context.getColor(android.R.color.darker_gray))
        }

        // Avatar click - select conversation
        tvAvatar.setOnClickListener {
            onAvatarClick?.invoke(position)
        }

        // Item click - read email
        row.setOnClickListener {
            onItemClick?.invoke(position)
        }

        return row
    }
}