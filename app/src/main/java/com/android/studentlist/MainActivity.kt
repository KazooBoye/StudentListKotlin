package com.android.studentlist

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.android.studentlist.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: StudentAdapter

    companion object {
        private const val REQUEST_ADD_STUDENT = 1
        private const val REQUEST_STUDENT_DETAIL = 2
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set up action bar
        supportActionBar?.title = "Danh sách sinh viên"

        // Initialize RecyclerView
        setupRecyclerView()

        // Load student list
        loadStudents()
    }

    private fun setupRecyclerView() {
        adapter = StudentAdapter(
            StudentManager.getAllStudents().toMutableList(),
            onItemClick = { student ->
                openStudentDetail(student)
            },
            onDeleteClick = { position ->
                // Delete is handled in detail activity
            }
        )

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    private fun loadStudents() {
        val students = StudentManager.getAllStudents()
        adapter = StudentAdapter(
            students.toMutableList(),
            onItemClick = { student ->
                openStudentDetail(student)
            },
            onDeleteClick = { position ->
                // Delete is handled in detail activity
            }
        )
        binding.recyclerView.adapter = adapter
    }

    private fun openStudentDetail(student: Student) {
        val intent = Intent(this, StudentDetailActivity::class.java)
        intent.putExtra(StudentDetailActivity.EXTRA_STUDENT_ID, student.id)
        startActivityForResult(intent, REQUEST_STUDENT_DETAIL)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.menu_add_student -> {
                openAddStudent()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun openAddStudent() {
        val intent = Intent(this, AddStudentActivity::class.java)
        startActivityForResult(intent, REQUEST_ADD_STUDENT)
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode == RESULT_OK) {
            // Reload the list when returning from add or detail activity
            loadStudents()
        }
    }
}
