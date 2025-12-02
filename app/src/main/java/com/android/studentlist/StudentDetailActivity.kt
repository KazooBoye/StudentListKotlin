package com.android.studentlist

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.android.studentlist.databinding.ActivityStudentDetailBinding

class StudentDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityStudentDetailBinding
    private lateinit var student: Student

    companion object {
        const val EXTRA_STUDENT_ID = "extra_student_id"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStudentDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set up action bar
        supportActionBar?.apply {
            title = "Chi tiết sinh viên"
            setDisplayHomeAsUpEnabled(true)
        }

        // Get student ID from intent
        val studentId = intent.getStringExtra(EXTRA_STUDENT_ID)
        if (studentId == null) {
            Toast.makeText(this, "Không tìm thấy thông tin sinh viên", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        // Load student data
        student = StudentManager.getStudent(studentId) ?: run {
            Toast.makeText(this, "Không tìm thấy thông tin sinh viên", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        // Display student data
        displayStudentData()

        // Button listeners
        binding.btnUpdate.setOnClickListener {
            updateStudent()
        }

        binding.btnDelete.setOnClickListener {
            confirmDelete()
        }
    }

    private fun displayStudentData() {
        binding.tvStudentId.text = student.id
        binding.etStudentName.setText(student.name)
        binding.etStudentPhone.setText(student.phone)
        binding.etStudentAddress.setText(student.address)
    }

    private fun updateStudent() {
        val name = binding.etStudentName.text.toString().trim()
        val phone = binding.etStudentPhone.text.toString().trim()
        val address = binding.etStudentAddress.text.toString().trim()

        // Validate input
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

        // Update student
        student.name = name
        student.phone = phone
        student.address = address

        if (StudentManager.updateStudent(student)) {
            Toast.makeText(this, "Đã cập nhật thông tin thành công", Toast.LENGTH_SHORT).show()
            setResult(RESULT_OK)
            finish()
        } else {
            Toast.makeText(this, "Cập nhật thất bại", Toast.LENGTH_SHORT).show()
        }
    }

    private fun confirmDelete() {
        AlertDialog.Builder(this)
            .setTitle("Xác nhận xóa")
            .setMessage("Bạn có chắc chắn muốn xóa sinh viên ${student.name}?")
            .setPositiveButton("Xóa") { _, _ ->
                deleteStudent()
            }
            .setNegativeButton("Hủy", null)
            .show()
    }

    private fun deleteStudent() {
        if (StudentManager.deleteStudent(student.id)) {
            Toast.makeText(this, "Đã xóa sinh viên thành công", Toast.LENGTH_SHORT).show()
            setResult(RESULT_OK)
            finish()
        } else {
            Toast.makeText(this, "Xóa sinh viên thất bại", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
