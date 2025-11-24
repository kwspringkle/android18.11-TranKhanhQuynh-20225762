package com.example.studentmanagement

import android.app.Activity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.ImageButton
import android.widget.TextView

class StudentAdapter(
    private val context: Activity,
    private val list: MutableList<Student>,
    private val onDeleteClick: ((Int) -> Unit)? = null
) : ArrayAdapter<Student>(context, R.layout.item_student, list) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val row = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_student, parent, false)

        val tvStudentName = row.findViewById<TextView>(R.id.tvStudentName)
        val tvMSSV = row.findViewById<TextView>(R.id.tvMSSV)
        val btnDelete = row.findViewById<ImageButton>(R.id.btnDelete)

        val student = list[position]

        tvStudentName.text = student.name
        tvMSSV.text = student.mssv
        btnDelete.isFocusable = false
        btnDelete.isFocusableInTouchMode = false
        btnDelete.isClickable = false

        // Gọi callback khi nhấn delete
        btnDelete.setOnClickListener {
            onDeleteClick?.invoke(position)
        }

        return row
    }
}