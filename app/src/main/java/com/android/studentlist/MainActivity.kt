package com.android.studentlist

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.android.studentlist.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: StudentAdapter
    private val studentList = mutableListOf<Student>()
    private var selectedStudentPosition: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initialize RecyclerView
        adapter = StudentAdapter(
            studentList,
            onItemClick = { student ->
                onStudentItemClick(student)
            },
            onDeleteClick = { position ->
                onDeleteStudent(position)
            }
        )

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        // Add some initial data
        initializeData()

        // Button listeners
        binding.btnAdd.setOnClickListener {
            addStudent()
        }

        binding.btnUpdate.setOnClickListener {
            updateStudent()
        }
    }

    private fun initializeData() {
        val initialStudents = listOf(
            Student("20200001", "Nguyễn Văn A"),
            Student("20200002", "Trần Thị B"),
            Student("20200003", "Lê Văn C"),
            Student("20200004", "Phạm Thị D"),
            Student("20200005", "Hoàng Văn E"),
            Student("20200006", "Vũ Thị F"),
            Student("20200007", "Đặng Văn G"),
            Student("20200008", "Bùi Thị H"),
            Student("20200009", "Hồ Văn I")
        )
        studentList.addAll(initialStudents)
        adapter.notifyDataSetChanged()
    }

    private fun addStudent() {
        val id = binding.etStudentId.text.toString().trim()
        val name = binding.etStudentName.text.toString().trim()

        if (id.isEmpty() || name.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show()
            return
        }

        // Check if student ID already exists
        val existingPosition = adapter.findStudentPosition(id)
        if (existingPosition != -1) {
            Toast.makeText(this, "Mã số sinh viên đã tồn tại", Toast.LENGTH_SHORT).show()
            return
        }

        val newStudent = Student(id, name)
        adapter.addStudent(newStudent)

        // Clear input fields
        clearInputFields()
        Toast.makeText(this, "Đã thêm sinh viên", Toast.LENGTH_SHORT).show()
    }

    private fun updateStudent() {
        if (selectedStudentPosition == -1) {
            Toast.makeText(this, "Vui lòng chọn sinh viên cần cập nhật", Toast.LENGTH_SHORT).show()
            return
        }

        val id = binding.etStudentId.text.toString().trim()
        val name = binding.etStudentName.text.toString().trim()

        if (id.isEmpty() || name.isEmpty()) {
            Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show()
            return
        }

        val updatedStudent = Student(id, name)
        adapter.updateStudent(selectedStudentPosition, updatedStudent)

        // Clear input fields and selection
        clearInputFields()
        selectedStudentPosition = -1
        Toast.makeText(this, "Đã cập nhật thông tin", Toast.LENGTH_SHORT).show()
    }

    private fun onStudentItemClick(student: Student) {
        binding.etStudentId.setText(student.id)
        binding.etStudentName.setText(student.name)
        selectedStudentPosition = adapter.findStudentPosition(student.id)
    }

    private fun onDeleteStudent(position: Int) {
        adapter.removeStudent(position)
        
        // If the deleted student was selected, clear the form
        if (position == selectedStudentPosition) {
            clearInputFields()
            selectedStudentPosition = -1
        } else if (position < selectedStudentPosition) {
            // Adjust selected position if a student before it was deleted
            selectedStudentPosition--
        }
        
        Toast.makeText(this, "Đã xóa sinh viên", Toast.LENGTH_SHORT).show()
    }

    private fun clearInputFields() {
        binding.etStudentId.text.clear()
        binding.etStudentName.text.clear()
        selectedStudentPosition = -1
    }
}
