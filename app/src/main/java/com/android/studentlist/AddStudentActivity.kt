package com.android.studentlist

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.android.studentlist.databinding.ActivityAddStudentBinding

class AddStudentActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddStudentBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddStudentBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set up action bar
        supportActionBar?.apply {
            title = "Thêm sinh viên"
            setDisplayHomeAsUpEnabled(true)
        }

        // Button listeners
        binding.btnSave.setOnClickListener {
            saveStudent()
        }

        binding.btnCancel.setOnClickListener {
            finish()
        }
    }

    private fun saveStudent() {
        val id = binding.etStudentId.text.toString().trim()
        val name = binding.etStudentName.text.toString().trim()
        val phone = binding.etStudentPhone.text.toString().trim()
        val address = binding.etStudentAddress.text.toString().trim()

        // Validate input
        if (id.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập mã số sinh viên", Toast.LENGTH_SHORT).show()
            binding.etStudentId.requestFocus()
            return
        }

        if (name.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập họ tên", Toast.LENGTH_SHORT).show()
            binding.etStudentName.requestFocus()
            return
        }

        if (phone.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập số điện thoại", Toast.LENGTH_SHORT).show()
            binding.etStudentPhone.requestFocus()
            return
        }

        if (address.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập địa chỉ", Toast.LENGTH_SHORT).show()
            binding.etStudentAddress.requestFocus()
            return
        }

        // Create new student
        val student = Student(id, name, phone, address)

        // Add to StudentManager
        if (StudentManager.addStudent(student)) {
            Toast.makeText(this, "Đã thêm sinh viên thành công", Toast.LENGTH_SHORT).show()
            setResult(RESULT_OK)
            finish()
        } else {
            Toast.makeText(this, "Mã số sinh viên đã tồn tại", Toast.LENGTH_SHORT).show()
            binding.etStudentId.requestFocus()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
