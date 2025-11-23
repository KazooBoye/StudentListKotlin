# Ứng dụng Quản lý Sinh viên - StudentList

## Mô tả
Ứng dụng Android quản lý danh sách sinh viên được xây dựng bằng Kotlin với API level 24. Ứng dụng cho phép thêm, xóa, cập nhật thông tin sinh viên thông qua giao diện người dùng trực quan.

## Cấu trúc dự án

### 1. Kiến trúc tổng quan
```
app/
├── src/main/
│   ├── java/com/android/studentlist/
│   │   ├── Student.kt                 # Data class
│   │   ├── StudentAdapter.kt          # RecyclerView Adapter
│   │   └── MainActivity.kt            # Activity chính
│   ├── res/
│   │   ├── layout/
│   │   │   ├── activity_main.xml      # Layout chính
│   │   │   └── item_student.xml       # Layout item sinh viên
│   │   ├── drawable/
│   │   │   └── button_background.xml  # Background cho button
│   │   └── values/
│   │       ├── themes.xml             # Theme ứng dụng
│   │       ├── colors.xml             # Màu sắc
│   │       └── strings.xml            # Chuỗi text
│   └── AndroidManifest.xml            # Manifest file
└── build.gradle.kts                   # Dependencies
```

## Chi tiết các thành phần

### 2. Data Model

#### Student.kt
```kotlin
data class Student(
    val id: String,      // Mã số sinh viên
    var name: String     // Họ tên sinh viên
)
```

**Chức năng:**
- Data class đại diện cho một sinh viên
- `id`: Mã số sinh viên (immutable)
- `name`: Họ tên sinh viên (có thể thay đổi)

### 3. View Layer

#### MainActivity.kt
**Các thuộc tính chính:**
- `binding: ActivityMainBinding` - ViewBinding cho activity
- `adapter: StudentAdapter` - Adapter cho RecyclerView
- `studentList: MutableList<Student>` - Danh sách sinh viên
- `selectedStudentPosition: Int` - Vị trí sinh viên đang được chọn

**Các phương thức chính:**

##### onCreate()
```kotlin
override fun onCreate(savedInstanceState: Bundle?)
```
- Khởi tạo ViewBinding
- Thiết lập RecyclerView với LinearLayoutManager
- Khởi tạo dữ liệu mẫu
- Thiết lập các listener cho button

##### initializeData()
```kotlin
private fun initializeData()
```
- Thêm 9 sinh viên mẫu vào danh sách
- Cập nhật adapter

##### addStudent()
```kotlin
private fun addStudent()
```
- Kiểm tra input không rỗng
- Kiểm tra mã số sinh viên không trùng lặp
- Thêm sinh viên mới vào danh sách
- Hiển thị Toast thông báo

##### updateStudent()
```kotlin
private fun updateStudent()
```
- Kiểm tra có sinh viên được chọn
- Kiểm tra input không rỗng
- Cập nhật thông tin sinh viên
- Reset form và selection

##### onStudentItemClick()
```kotlin
private fun onStudentItemClick(student: Student)
```
- Hiển thị thông tin sinh viên lên EditText
- Lưu vị trí sinh viên được chọn

##### onDeleteStudent()
```kotlin
private fun onDeleteStudent(position: Int)
```
- Xóa sinh viên khỏi danh sách
- Cập nhật selection nếu cần
- Hiển thị Toast thông báo

##### clearInputFields()
```kotlin
private fun clearInputFields()
```
- Xóa nội dung các EditText
- Reset selection

### 4. Adapter Layer

#### StudentAdapter.kt
**Constructor parameters:**
- `students: MutableList<Student>` - Danh sách sinh viên
- `onItemClick: (Student) -> Unit` - Callback khi click vào item
- `onDeleteClick: (Int) -> Unit` - Callback khi click nút delete

**Inner class: StudentViewHolder**
```kotlin
inner class StudentViewHolder(private val binding: ItemStudentBinding)
```
- ViewHolder sử dụng ViewBinding
- Bind dữ liệu sinh viên vào view
- Thiết lập click listeners

**Các phương thức:**

##### onCreateViewHolder()
```kotlin
override fun onCreateViewHolder(parent: ViewGroup, viewType: Int)
```
- Inflate layout item_student.xml
- Tạo ViewHolder mới

##### onBindViewHolder()
```kotlin
override fun onBindViewHolder(holder: StudentViewHolder, position: Int)
```
- Bind dữ liệu sinh viên tại vị trí `position`

##### getItemCount()
```kotlin
override fun getItemCount(): Int
```
- Trả về số lượng sinh viên trong danh sách

##### addStudent()
```kotlin
fun addStudent(student: Student)
```
- Thêm sinh viên vào cuối danh sách
- Notify adapter về item mới

##### removeStudent()
```kotlin
fun removeStudent(position: Int)
```
- Xóa sinh viên tại vị trí `position`
- Notify adapter về item bị xóa

##### updateStudent()
```kotlin
fun updateStudent(position: Int, student: Student)
```
- Cập nhật thông tin sinh viên tại vị trí `position`
- Notify adapter về item thay đổi

##### findStudentPosition()
```kotlin
fun findStudentPosition(studentId: String): Int
```
- Tìm vị trí của sinh viên theo mã số
- Trả về -1 nếu không tìm thấy

## UI Components và Layout

### 5. Layout Files

#### activity_main.xml
**Root container:** ScrollView
- Cho phép scroll khi bàn phím xuất hiện
- `fillViewport="true"` để fill toàn bộ màn hình

**Components:**

##### EditText - Mã số sinh viên
```xml
<EditText android:id="@+id/etStudentId" />
```
- Hint: "Mã số sinh viên"
- Input type: text
- Background: transparent với underline

##### EditText - Họ tên
```xml
<EditText android:id="@+id/etStudentName" />
```
- Hint: "Họ tên"
- Input type: textPersonName
- Background: transparent với underline

##### View - Divider
```xml
<View android:layout_height="1dp" />
```
- Đường kẻ phân cách màu #CCCCCC

##### AppCompatButton - Add
```xml
<androidx.appcompat.widget.AppCompatButton android:id="@+id/btnAdd" />
```
- Text: "Add"
- Background: @drawable/button_background
- Text color: #FFFFFF (trắng)
- Padding: 32dp horizontal, 12dp vertical
- Rounded corners: 24dp

##### AppCompatButton - Update
```xml
<androidx.appcompat.widget.AppCompatButton android:id="@+id/btnUpdate" />
```
- Text: "Update"
- Background: @drawable/button_background
- Text color: #FFFFFF (trắng)
- Padding: 32dp horizontal, 12dp vertical
- Rounded corners: 24dp

##### RecyclerView
```xml
<androidx.recyclerview.widget.RecyclerView android:id="@+id/recyclerView" />
```
- Layout manager: LinearLayoutManager (vertical)
- Min height: 400dp
- Hiển thị danh sách sinh viên

#### item_student.xml
**Root container:** LinearLayout (horizontal)
- Padding: 16dp

**Components:**

##### LinearLayout - Student Info (clickable)
```xml
<LinearLayout android:id="@+id/studentItemLayout" />
```
- Layout weight: 1 (chiếm phần còn lại)
- Background: selectableItemBackground
- Chứa TextView cho tên và mã SV

##### TextView - Student Name
```xml
<TextView android:id="@+id/tvStudentName" />
```
- Text size: 20sp
- Text color: #000000 (đen)
- Text style: normal

##### TextView - Student ID
```xml
<TextView android:id="@+id/tvStudentId" />
```
- Text size: 16sp
- Text color: #666666 (xám)
- Margin top: 4dp

##### ImageView - Delete Button
```xml
<ImageView android:id="@+id/btnDelete" />
```
- Size: 48dp x 48dp
- Source: @android:drawable/ic_menu_delete
- Tint: #000000 (đen)
- Background: selectableItemBackgroundBorderless
- Padding: 8dp

### 6. Drawable Resources

#### button_background.xml
```xml
<shape android:shape="rectangle">
    <solid android:color="#5E4FA2" />
    <corners android:radius="24dp" />
</shape>
```
- Shape: Rectangle
- Color: #5E4FA2 (màu tím)
- Corner radius: 24dp (bo tròn)

### 7. Theme và Styling

#### themes.xml
```xml
<style name="Theme.StudentList" parent="Theme.MaterialComponents.Light.NoActionBar">
```
- Parent: MaterialComponents Light (không có ActionBar)
- Primary color: purple_500
- Status bar color: purple_700

**Lý do chọn NoActionBar:**
- Tránh ActionBar che EditText
- UI sạch hơn, tập trung vào nội dung
- Toàn quyền kiểm soát layout

## Tính năng chính

### 8. Use Cases

#### UC1: Thêm sinh viên mới
1. Người dùng nhập mã số sinh viên vào `etStudentId`
2. Người dùng nhập họ tên vào `etStudentName`
3. Người dùng nhấn button "Add"
4. Hệ thống kiểm tra:
   - Input không rỗng
   - Mã số sinh viên chưa tồn tại
5. Thêm sinh viên vào cuối danh sách
6. Hiển thị Toast "Đã thêm sinh viên"
7. Xóa nội dung các EditText

#### UC2: Xóa sinh viên
1. Người dùng nhấn icon thùng rác trên item sinh viên
2. Hệ thống xóa sinh viên khỏi danh sách
3. Nếu sinh viên đang được chọn, xóa selection
4. Hiển thị Toast "Đã xóa sinh viên"

#### UC3: Cập nhật thông tin sinh viên
1. Người dùng nhấn vào item sinh viên trong danh sách
2. Thông tin sinh viên hiển thị lên EditText
3. Người dùng chỉnh sửa họ tên trong `etStudentName`
4. Người dùng nhấn button "Update"
5. Hệ thống kiểm tra:
   - Có sinh viên được chọn
   - Input không rỗng
6. Cập nhật thông tin sinh viên
7. Hiển thị Toast "Đã cập nhật thông tin"
8. Xóa nội dung các EditText và reset selection

## Dependencies

### 9. Build Configuration

#### build.gradle.kts
```kotlin
android {
    compileSdk = 36
    minSdk = 24
    targetSdk = 36
    
    buildFeatures {
        viewBinding = true
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.17.0")
    implementation("androidx.appcompat:appcompat:1.7.1")
    implementation("com.google.android.material:material:1.13.0")
    implementation("androidx.recyclerview:recyclerview:1.3.2")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
}
```

**ViewBinding:**
- Thay thế findViewById()
- Type-safe view access
- Null-safe

## Validation và Error Handling

### 10. Kiểm tra dữ liệu

#### Thêm sinh viên
- Input không được rỗng → Toast: "Vui lòng nhập đầy đủ thông tin"
- Mã số sinh viên không được trùng → Toast: "Mã số sinh viên đã tồn tại"

#### Cập nhật sinh viên
- Phải có sinh viên được chọn → Toast: "Vui lòng chọn sinh viên cần cập nhật"
- Input không được rỗng → Toast: "Vui lòng nhập đầy đủ thông tin"

## Màu sắc sử dụng

### 11. Color Palette

| Tên | Hex Code | Sử dụng |
|-----|----------|---------|
| Button Background | #5E4FA2 | Background của button Add/Update |
| Text Primary | #000000 | Text màu đen chính |
| Text Secondary | #666666 | Text mã sinh viên (xám) |
| Text Hint | #999999 | Hint text trong EditText |
| Divider | #CCCCCC | Đường kẻ phân cách |
| White | #FFFFFF | Text trên button, background |

