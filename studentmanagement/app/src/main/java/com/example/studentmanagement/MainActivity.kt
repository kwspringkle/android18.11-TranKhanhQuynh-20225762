package com.example.studentmanagement

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var edtMSSV: EditText
    private lateinit var edtName: EditText
    private lateinit var btnAdd: Button
    private lateinit var btnUpdate: Button
    private lateinit var listView: ListView

    private val studentList = ArrayList<Student>()
    private lateinit var adapter: StudentAdapter  // Dùng StudentAdapter custom

    private var selectedIndex = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Ánh xạ View
        edtMSSV = findViewById(R.id.edtMSSV)
        edtName = findViewById(R.id.edtName)
        btnAdd = findViewById(R.id.btnAdd)
        btnUpdate = findViewById(R.id.btnUpdate)
        listView = findViewById(R.id.listView)

        // Khởi tạo StudentAdapter với layout custom
        adapter = StudentAdapter(this, studentList) { position ->
            // Xử lý xóa với dialog xác nhận (thay cho long click)
            AlertDialog.Builder(this)
                .setTitle("Xác nhận xóa")
                .setMessage("Bạn có chắc chắn muốn xóa sinh viên '${studentList[position].name}' không?")
                .setPositiveButton("Xóa") { _, _ ->
                    studentList.removeAt(position)
                    adapter.notifyDataSetChanged()

                    // Reset form nếu đang sửa item bị xóa
                    if (selectedIndex == position) {
                        clearForm()
                    } else if (selectedIndex > position) {
                        selectedIndex--
                    }
                }
                .setNegativeButton("Hủy", null)
                .show()
        }
        listView.adapter = adapter

        // Thiết lập trạng thái ban đầu cho các nút
        clearForm()


        // 1. Sự kiện thêm sinh viên
        btnAdd.setOnClickListener {
            val mssv = edtMSSV.text.toString().trim()
            val name = edtName.text.toString().trim()

            if (mssv.isNotEmpty() && name.isNotEmpty()) {
                // Kiểm tra xem MSSV đã tồn tại chưa
                if (studentList.any { it.mssv == mssv }) {
                    Toast.makeText(this, "MSSV này đã tồn tại!", Toast.LENGTH_SHORT).show()
                } else {
                    val newStudent = Student(mssv, name)
                    studentList.add(newStudent)
                    adapter.notifyDataSetChanged()
                    clearForm()
                }
            } else {
                Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show()
            }
        }

        // 2. Sự kiện chọn sinh viên để sửa (Click)
        listView.setOnItemClickListener { _, _, position, _ ->
            selectedIndex = position
            val selectedStudent = studentList[position]

            // Load thông tin lên form
            edtMSSV.setText(selectedStudent.mssv)
            edtName.setText(selectedStudent.name)

            // Đặt trạng thái nút và EditText
            btnUpdate.isEnabled = true
            btnAdd.isEnabled = false
            edtMSSV.isEnabled = true
            edtMSSV.requestFocus()
        }

        // 3. Sự kiện cập nhật sinh viên
        btnUpdate.setOnClickListener {
            if (selectedIndex != -1) {
                val mssv = edtMSSV.text.toString().trim()
                val name = edtName.text.toString().trim()

                if (mssv.isNotEmpty() && name.isNotEmpty()) {
                    // Kiểm tra trùng MSSV (trừ sinh viên đang được chọn)
                    val isDuplicate = studentList
                        .filterIndexed { index, _ -> index != selectedIndex }
                        .any { it.mssv == mssv }

                    if (isDuplicate) {
                        Toast.makeText(this, "MSSV này đã tồn tại!", Toast.LENGTH_SHORT).show()
                    } else {
                        // Cập nhật cả MSSV và tên
                        studentList[selectedIndex].mssv = mssv
                        studentList[selectedIndex].name = name
                        adapter.notifyDataSetChanged()
                        clearForm()
                    }
                } else {
                    Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    private fun clearForm() {
        edtMSSV.text.clear()
        edtName.text.clear()
        selectedIndex = -1

        // Reset trạng thái các nút và EditText về ban đầu
        btnAdd.isEnabled = true
        btnUpdate.isEnabled = false
        edtMSSV.isEnabled = true
        edtMSSV.requestFocus()
    }
}