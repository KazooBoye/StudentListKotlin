package com.android.studentlist

object StudentManager {
    private val students = mutableListOf<Student>()
    
    init {
        // Initialize with sample data
        students.addAll(listOf(
            Student("20200001", "Nguyễn Văn A", "0901234567", "Hà Nội"),
            Student("20200002", "Trần Thị B", "0912345678", "Hồ Chí Minh"),
            Student("20200003", "Lê Văn C", "0923456789", "Đà Nẵng"),
            Student("20200004", "Phạm Thị D", "0934567890", "Hải Phòng"),
            Student("20200005", "Hoàng Văn E", "0945678901", "Cần Thơ"),
            Student("20200006", "Vũ Thị F", "0956789012", "Huế"),
            Student("20200007", "Đặng Văn G", "0967890123", "Nha Trang"),
            Student("20200008", "Bùi Thị H", "0978901234", "Vũng Tàu"),
            Student("20200009", "Hồ Văn I", "0989012345", "Đà Lạt")
        ))
    }
    
    fun getAllStudents(): List<Student> = students.toList()
    
    fun getStudent(id: String): Student? = students.find { it.id == id }
    
    fun addStudent(student: Student): Boolean {
        if (students.any { it.id == student.id }) {
            return false // Student ID already exists
        }
        students.add(student)
        return true
    }
    
    fun updateStudent(student: Student): Boolean {
        val index = students.indexOfFirst { it.id == student.id }
        if (index != -1) {
            students[index] = student
            return true
        }
        return false
    }
    
    fun deleteStudent(id: String): Boolean {
        return students.removeIf { it.id == id }
    }
    
    fun studentExists(id: String): Boolean {
        return students.any { it.id == id }
    }
}
