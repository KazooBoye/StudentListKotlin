# Ứng dụng Quản lý Sinh viên - Phiên bản Multi-Activity

## Mô tả
Ứng dụng Android quản lý danh sách sinh viên được xây dựng bằng Kotlin với API level 24. Phiên bản này sử dụng kiến trúc multi-activity với các màn hình riêng biệt cho xem danh sách, thêm mới và xem chi tiết sinh viên.

## Tính năng chính

### 1. Màn hình Danh sách Sinh viên (MainActivity)
- Hiển thị danh sách tất cả sinh viên với MSSV và Họ tên
- Option menu với nút "Thêm sinh viên"
- Nhấn vào sinh viên để xem chi tiết

### 2. Màn hình Thêm Sinh viên (AddStudentActivity)
- Form nhập đầy đủ thông tin: MSSV, Họ tên, Số điện thoại, Địa chỉ
- Kiểm tra MSSV không trùng lặp
- Nút Lưu và Hủy

### 3. Màn hình Chi tiết Sinh viên (StudentDetailActivity)
- Hiển thị đầy đủ thông tin sinh viên
- MSSV không thể chỉnh sửa
- Cho phép cập nhật: Họ tên, Số điện thoại, Địa chỉ
- Nút Cập nhật và Xóa
- Xác nhận trước khi xóa

## Cấu trúc dự án

```
app/
├── src/main/
│   ├── java/com/android/studentlist/
│   │   ├── Student.kt                 # Data class với 4 fields
│   │   ├── StudentManager.kt          # Singleton quản lý dữ liệu
│   │   ├── StudentAdapter.kt          # RecyclerView Adapter
│   │   ├── MainActivity.kt            # Activity danh sách
│   │   ├── AddStudentActivity.kt      # Activity thêm mới
│   │   └── StudentDetailActivity.kt   # Activity chi tiết
│   ├── res/
│   │   ├── layout/
│   │   │   ├── activity_main.xml           # Layout danh sách
│   │   │   ├── activity_add_student.xml    # Layout thêm mới
│   │   │   ├── activity_student_detail.xml # Layout chi tiết
│   │   │   └── item_student.xml            # Layout item
│   │   ├── menu/
│   │   │   └── main_menu.xml          # Option menu
│   │   ├── drawable/
│   │   │   └── button_background.xml  # Background cho button
│   │   └── values/
│   │       ├── themes.xml
│   │       ├── colors.xml
│   │       └── strings.xml
│   └── AndroidManifest.xml
└── build.gradle.kts
```

## Chi tiết các thành phần

### 1. Data Model

#### Student.kt
```kotlin
data class Student(
    val id: String,          // Mã số sinh viên (không đổi)
    var name: String,        // Họ tên
    var phone: String,       // Số điện thoại
    var address: String      // Địa chỉ
) : Serializable
```

**Serializable:** Cho phép truyền object qua Intent

### 2. Data Management

#### StudentManager.kt
Singleton object quản lý tập trung danh sách sinh viên:

**Thuộc tính:**
- `students: MutableList<Student>` - Danh sách sinh viên

**Phương thức:**

##### getAllStudents()
```kotlin
fun getAllStudents(): List<Student>
```
- Trả về danh sách tất cả sinh viên (immutable copy)

##### getStudent()
```kotlin
fun getStudent(id: String): Student?
```
- Tìm sinh viên theo MSSV
- Trả về null nếu không tìm thấy

##### addStudent()
```kotlin
fun addStudent(student: Student): Boolean
```
- Thêm sinh viên mới
- Kiểm tra MSSV không trùng
- Trả về true nếu thành công

##### updateStudent()
```kotlin
fun updateStudent(student: Student): Boolean
```
- Cập nhật thông tin sinh viên
- Trả về true nếu thành công

##### deleteStudent()
```kotlin
fun deleteStudent(id: String): Boolean
```
- Xóa sinh viên theo MSSV
- Trả về true nếu thành công

##### studentExists()
```kotlin
fun studentExists(id: String): Boolean
```
- Kiểm tra MSSV đã tồn tại

**Dữ liệu mẫu:**
- 9 sinh viên được khởi tạo sẵn với đầy đủ thông tin

### 3. Activity Layer

#### MainActivity.kt

**Chức năng chính:**
- Hiển thị danh sách sinh viên trong RecyclerView
- Option menu để mở AddStudentActivity
- Click vào item để mở StudentDetailActivity
- Tự động refresh danh sách khi quay lại

**Phương thức quan trọng:**

##### setupRecyclerView()
```kotlin
private fun setupRecyclerView()
```
- Khởi tạo adapter với callback onItemClick
- Thiết lập LinearLayoutManager

##### loadStudents()
```kotlin
private fun loadStudents()
```
- Load danh sách từ StudentManager
- Cập nhật adapter

##### openStudentDetail()
```kotlin
private fun openStudentDetail(student: Student)
```
- Tạo Intent với EXTRA_STUDENT_ID
- Start StudentDetailActivity với requestCode

##### onCreateOptionsMenu()
```kotlin
override fun onCreateOptionsMenu(menu: Menu?): Boolean
```
- Inflate main_menu.xml

##### onOptionsItemSelected()
```kotlin
override fun onOptionsItemSelected(item: MenuItem): Boolean
```
- Xử lý click menu item
- Mở AddStudentActivity

##### onActivityResult()
```kotlin
override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?)
```
- Nhận kết quả từ các activity con
- Reload danh sách nếu có thay đổi

**Constants:**
- `REQUEST_ADD_STUDENT = 1` - Request code cho AddStudentActivity
- `REQUEST_STUDENT_DETAIL = 2` - Request code cho StudentDetailActivity

#### AddStudentActivity.kt

**Chức năng chính:**
- Form nhập thông tin sinh viên mới
- Validation đầy đủ
- Back button trên ActionBar
- Nút Lưu và Hủy

**Phương thức quan trọng:**

##### saveStudent()
```kotlin
private fun saveStudent()
```
- Validate tất cả fields
- Tạo Student object mới
- Gọi StudentManager.addStudent()
- Kiểm tra MSSV trùng lặp
- Set RESULT_OK và finish() nếu thành công

**Validation:**
1. MSSV không rỗng
2. Họ tên không rỗng
3. Số điện thoại không rỗng
4. Địa chỉ không rỗng
5. MSSV không trùng với sinh viên đã có

##### onSupportNavigateUp()
```kotlin
override fun onSupportNavigateUp(): Boolean
```
- Xử lý back button trên ActionBar
- Quay về MainActivity

**UI Components:**
- 4 EditText cho MSSV, Họ tên, SĐT, Địa chỉ
- Button Hủy (transparent background)
- Button Lưu (màu tím)
- ScrollView để hiển thị đầy đủ khi bàn phím xuất hiện

#### StudentDetailActivity.kt

**Chức năng chính:**
- Hiển thị thông tin chi tiết sinh viên
- MSSV chỉ đọc (TextView)
- Cho phép chỉnh sửa Họ tên, SĐT, Địa chỉ
- Nút Cập nhật và Xóa
- Confirmation dialog trước khi xóa

**Phương thức quan trọng:**

##### onCreate()
```kotlin
override fun onCreate(savedInstanceState: Bundle?)
```
- Lấy STUDENT_ID từ Intent
- Load thông tin sinh viên từ StudentManager
- Hiển thị lên UI

##### displayStudentData()
```kotlin
private fun displayStudentData()
```
- Hiển thị MSSV (TextView)
- Fill EditText với thông tin hiện tại

##### updateStudent()
```kotlin
private fun updateStudent()
```
- Validate input
- Cập nhật student object
- Gọi StudentManager.updateStudent()
- Set RESULT_OK và finish()

##### confirmDelete()
```kotlin
private fun confirmDelete()
```
- Hiển thị AlertDialog xác nhận
- Title: "Xác nhận xóa"
- Message: Tên sinh viên
- Positive button: "Xóa" → gọi deleteStudent()
- Negative button: "Hủy"

##### deleteStudent()
```kotlin
private fun deleteStudent()
```
- Gọi StudentManager.deleteStudent()
- Set RESULT_OK và finish()

**Constants:**
- `EXTRA_STUDENT_ID = "extra_student_id"` - Key cho Intent extra

**UI Components:**
- TextView cho MSSV (read-only)
- 3 EditText cho Họ tên, SĐT, Địa chỉ
- Button Xóa (màu đỏ, transparent background)
- Button Cập nhật (màu tím)

### 4. Adapter Layer

#### StudentAdapter.kt

**Constructor parameters:**
- `students: MutableList<Student>` - Danh sách sinh viên
- `onItemClick: (Student) -> Unit` - Callback khi click item
- `onDeleteClick: (Int) -> Unit` - Callback khi click delete (không dùng nữa)

**Thay đổi so với phiên bản cũ:**
- Xóa nút delete khỏi item
- Click vào toàn bộ item để mở detail
- Đơn giản hóa layout

**ViewHolder:**
```kotlin
inner class StudentViewHolder(private val binding: ItemStudentBinding)
```
- Bind name và id
- Set click listener cho root view

### 5. Layout Files

#### activity_main.xml
```xml
<LinearLayout>
    <RecyclerView android:id="@+id/recyclerView" />
</LinearLayout>
```
- Layout đơn giản chỉ chứa RecyclerView
- Full screen
- Background màu trắng

#### activity_add_student.xml
```xml
<ScrollView>
    <LinearLayout>
        <TextView label="Thêm sinh viên mới" />
        <EditText etStudentId />
        <EditText etStudentName />
        <EditText etStudentPhone />
        <EditText etStudentAddress />
        <Button btnCancel />
        <Button btnSave />
    </LinearLayout>
</ScrollView>
```

**Đặc điểm:**
- ScrollView để scroll khi bàn phím hiện
- Label cho mỗi field
- Underline divider
- Button layout horizontal, aligned right

#### activity_student_detail.xml
```xml
<ScrollView>
    <LinearLayout>
        <TextView label="Thông tin sinh viên" />
        <TextView tvStudentId /> <!-- Read-only -->
        <EditText etStudentName />
        <EditText etStudentPhone />
        <EditText etStudentAddress />
        <Button btnDelete />
        <Button btnUpdate />
    </LinearLayout>
</ScrollView>
```

**Đặc điểm:**
- MSSV là TextView (không chỉnh sửa)
- 3 EditText cho các field có thể update
- Button Xóa màu đỏ
- Button Cập nhật màu tím

#### item_student.xml
```xml
<LinearLayout>
    <TextView tvStudentName />
    <TextView tvStudentId />
</LinearLayout>
```

**Đặc điểm:**
- Layout đơn giản, vertical orientation
- Clickable và focusable
- SelectableItemBackground ripple effect
- Không có nút delete

### 6. Menu Resources

#### main_menu.xml
```xml
<menu>
    <item
        android:id="@+id/menu_add_student"
        android:icon="@android:drawable/ic_menu_add"
        android:title="Thêm sinh viên"
        app:showAsAction="always" />
</menu>
```

**Đặc điểm:**
- Icon dấu cộng từ Android system
- Luôn hiển thị trên ActionBar (showAsAction="always")

### 7. Navigation Flow

```
MainActivity (Danh sách)
    ├─ Option Menu → AddStudentActivity (Thêm mới)
    │                      │
    │                      └─ Save → Back to MainActivity (refresh)
    │
    └─ Click item → StudentDetailActivity (Chi tiết)
                           │
                           ├─ Update → Back to MainActivity (refresh)
                           └─ Delete → Back to MainActivity (refresh)
```

**Activity Result Pattern:**
- AddStudentActivity và StudentDetailActivity đều trả về RESULT_OK khi có thay đổi
- MainActivity reload danh sách trong onActivityResult()

### 8. Intent Data Passing

#### Từ MainActivity → StudentDetailActivity
```kotlin
intent.putExtra(StudentDetailActivity.EXTRA_STUDENT_ID, student.id)
```
- Chỉ truyền STUDENT_ID (String)
- StudentDetailActivity tự load data từ StudentManager

**Ưu điểm:**
- Dữ liệu luôn được đồng bộ
- Không cần truyền toàn bộ object
- Tránh mất đồng bộ khi data thay đổi

## Use Cases chi tiết

### UC1: Xem danh sách sinh viên
1. Mở app → MainActivity hiển thị
2. Danh sách sinh viên load từ StudentManager
3. Mỗi item hiển thị Họ tên và MSSV
4. Scroll để xem tất cả sinh viên

### UC2: Thêm sinh viên mới
1. Ở MainActivity, nhấn icon "+" trên ActionBar
2. AddStudentActivity mở ra
3. Nhập đầy đủ 4 thông tin:
   - Mã số sinh viên
   - Họ tên
   - Số điện thoại
   - Địa chỉ
4. Nhấn "Lưu"
5. Hệ thống validate:
   - Tất cả field không rỗng
   - MSSV chưa tồn tại
6. Nếu hợp lệ:
   - Thêm vào StudentManager
   - Toast "Đã thêm sinh viên thành công"
   - Quay về MainActivity
   - Danh sách tự động refresh
7. Nếu không hợp lệ:
   - Hiển thị lỗi tương ứng
   - Focus vào field lỗi

### UC3: Xem chi tiết sinh viên
1. Ở MainActivity, nhấn vào một sinh viên
2. StudentDetailActivity mở ra
3. Hiển thị đầy đủ thông tin:
   - MSSV (read-only)
   - Họ tên (editable)
   - Số điện thoại (editable)
   - Địa chỉ (editable)

### UC4: Cập nhật thông tin sinh viên
1. Ở StudentDetailActivity
2. Chỉnh sửa Họ tên, SĐT hoặc Địa chỉ
3. Nhấn "Cập nhật"
4. Hệ thống validate tất cả field không rỗng
5. Nếu hợp lệ:
   - Cập nhật StudentManager
   - Toast "Đã cập nhật thông tin thành công"
   - Quay về MainActivity
   - Danh sách tự động refresh
6. Nếu không hợp lệ:
   - Hiển thị lỗi
   - Focus vào field lỗi

### UC5: Xóa sinh viên
1. Ở StudentDetailActivity
2. Nhấn nút "Xóa"
3. Dialog xác nhận hiện ra:
   - Title: "Xác nhận xóa"
   - Message: "Bạn có chắc chắn muốn xóa sinh viên [Tên]?"
   - Button: "Xóa" và "Hủy"
4. Nếu nhấn "Xóa":
   - Xóa khỏi StudentManager
   - Toast "Đã xóa sinh viên thành công"
   - Quay về MainActivity
   - Danh sách tự động refresh
5. Nếu nhấn "Hủy":
   - Đóng dialog, không làm gì

## Validation Rules

### Thêm sinh viên mới
| Field | Rule | Error Message |
|-------|------|---------------|
| MSSV | Không rỗng | "Vui lòng nhập mã số sinh viên" |
| MSSV | Không trùng | "Mã số sinh viên đã tồn tại" |
| Họ tên | Không rỗng | "Vui lòng nhập họ tên" |
| SĐT | Không rỗng | "Vui lòng nhập số điện thoại" |
| Địa chỉ | Không rỗng | "Vui lòng nhập địa chỉ" |

### Cập nhật sinh viên
| Field | Rule | Error Message |
|-------|------|---------------|
| Họ tên | Không rỗng | "Vui lòng nhập họ tên" |
| SĐT | Không rỗng | "Vui lòng nhập số điện thoại" |
| Địa chỉ | Không rỗng | "Vui lòng nhập địa chỉ" |

## UI/UX Features

### ActionBar
- MainActivity: "Danh sách sinh viên"
- AddStudentActivity: "Thêm sinh viên" + back button
- StudentDetailActivity: "Chi tiết sinh viên" + back button

### Colors
| Element | Color Code | Usage |
|---------|------------|-------|
| Primary Button | #5E4FA2 | Background button Lưu, Cập nhật |
| Delete Button | #D32F2F | Text color button Xóa |
| Cancel Button | #666666 | Text color button Hủy |
| Text Primary | #000000 | Tên sinh viên, labels |
| Text Secondary | #666666 | MSSV, labels nhỏ |
| Text Hint | #999999 | Placeholder EditText |
| Divider | #CCCCCC | Underline EditText |
| Background | #FFFFFF | Background màn hình |

### Button Styles
**Primary Button (Lưu, Cập nhật):**
- Background: #5E4FA2 (tím)
- Text color: Trắng
- Border radius: 24dp
- Padding: 32dp horizontal, 12dp vertical

**Secondary Button (Hủy, Xóa):**
- Background: Transparent
- Text color: #666666 (Hủy) hoặc #D32F2F (Xóa)
- Padding: 24dp horizontal, 12dp vertical

### Feedback
- Toast messages cho mọi action
- Alert dialog trước khi xóa
- Focus vào field lỗi khi validation fail
- Ripple effect khi click item

## Dependencies

```kotlin
dependencies {
    implementation("androidx.core:core-ktx:1.17.0")
    implementation("androidx.appcompat:appcompat:1.7.1")
    implementation("com.google.android.material:material:1.13.0")
    implementation("androidx.recyclerview:recyclerview:1.3.2")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
}
```

**ViewBinding:**
```kotlin
buildFeatures {
    viewBinding = true
}
```

## Ưu điểm của kiến trúc Multi-Activity

### 1. Separation of Concerns
- Mỗi màn hình một Activity riêng
- Logic rõ ràng, dễ maintain
- Dễ test từng màn hình độc lập

### 2. Lifecycle Management
- Android tự động quản lý lifecycle
- Back stack tự động
- State restoration khi rotate

### 3. Intent-based Navigation
- Clear navigation flow
- Truyền data qua Intent
- Activity result pattern

### 4. Centralized Data Management
- StudentManager singleton
- Dữ liệu đồng bộ giữa các Activity
- Single source of truth

## So sánh với phiên bản Single Activity

| Aspect | Single Activity | Multi-Activity |
|--------|----------------|----------------|
| Form nhập liệu | Inline EditText | Separate Activity |
| Navigation | Nút Add/Update | Option Menu + Intent |
| Delete | Icon trên item | Button ở detail |
| Data flow | Direct manipulation | Manager + Reload |
| Complexity | Đơn giản hơn | Phức tạp hơn |
| Scalability | Hạn chế | Dễ mở rộng |
| User Experience | Ít màn hình | Nhiều màn hình |

## Cải thiện có thể thực hiện

### 1. Architecture
- Áp dụng MVVM với ViewModel
- LiveData/StateFlow cho reactive UI
- Repository pattern
- Room Database cho persistent storage

### 2. UI/UX
- Material Design 3
- Custom animations giữa các Activity
- Floating Action Button thay vì menu
- Bottom navigation nếu có thêm features
- Empty state khi chưa có sinh viên
- Loading state
- Error handling UI

### 3. Features
- Search/Filter sinh viên
- Sort theo tên/MSSV
- Export/Import data
- Backup/Restore
- Settings screen
- Dark mode

### 4. Validation
- Regex cho SĐT (format đúng)
- Regex cho MSSV (format trường)
- Real-time validation
- Error messages dưới EditText

### 5. Testing
- Unit tests cho StudentManager
- UI tests cho các Activity
- Integration tests

### 6. Performance
- Pagination cho danh sách lớn
- DiffUtil cho RecyclerView
- ViewHolder optimization

## Kết luận

Phiên bản Multi-Activity của ứng dụng StudentList mang lại:

**Ưu điểm:**
- Cấu trúc rõ ràng, dễ hiểu
- Phân tách màn hình hợp lý
- Dễ mở rộng thêm features
- Theo đúng Android best practices
- User experience tốt hơn với các màn hình chuyên biệt

**Đã học được:**
- Multi-Activity architecture
- Intent và Activity Result
- Option Menu
- AlertDialog
- ViewBinding
- Singleton pattern
- Navigation flow
- Data management

Ứng dụng này là nền tảng tốt để học về phát triển Android và có thể mở rộng thành ứng dụng production với database, API, và nhiều tính năng nâng cao khác.
