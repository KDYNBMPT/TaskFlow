# TaskFlow - Ứng Dụng Quản Lý Công Việc Cá Nhân (Android)

**TaskFlow** là ứng dụng di động quản lý công việc cá nhân giúp người dùng dễ dàng theo dõi, sắp xếp và hoàn thành các nhiệm vụ hàng ngày một cách khoa học và hiệu quả. Project được xây dựng trên nền tảng Android Native (Java).

---

## 📌 1. Các Tính Năng Hiện Có

### 🔐 1.1. Quản lý Tài khoản & Phân biệt dữ liệu
* **Tài khoản Cục bộ (Guest Mode):** Cho phép trải nghiệm ứng dụng ngay lập tức với tài khoản mặc định trên thiết bị mà không bắt buộc phải đăng ký.
* **Đăng ký / Đăng nhập:** Cho phép người dùng tạo tài khoản mới (kiểm tra tên đăng nhập duy nhất, độ dài mật khẩu >= 8 ký tự và xác nhận mật khẩu) và đăng nhập an toàn.
* **Quản lý Phiên (Session Manager):** Duy trì trạng thái đăng nhập người dùng thông qua `SharedPreferences`.
* **Phân tách Dữ liệu (Multi-user Isolation):** Dữ liệu công việc được liên kết theo mã người dùng (`MaNguoiDung`), đảm bảo tính riêng tư của từng tài khoản.

### 📝 1.2. Quản lý Công việc (Task CRUD)
* **Thêm công việc mới:**
  * Đặt tên công việc, ghi chú mô tả chi tiết.
  * Chọn mức độ ưu tiên: **Thấp**, **Trung bình**, **Cao**.
  * Đặt trạng thái ban đầu: **Chưa thực hiện**, **Đang thực hiện**.
  * Chọn ngày đến hạn từ `DatePicker` hoặc tùy chọn **Không có thời hạn**.
* **Xem & Tìm kiếm công việc:**
  * Tìm kiếm từ khóa theo tên công việc tức thì (Real-time Search via `TextWatcher`).
  * Bộ lọc linh hoạt theo trạng thái: **Tất cả**, **Chưa thực hiện**, **Đang thực hiện**, **Đã hoàn thành**, **Quá hạn**.
* **Xem chi tiết công việc:**
  * Hiển thị đầy đủ các trường thông tin: Mã công việc, Tên, Mô tả, Độ ưu tiên, Trạng thái, Ngày tạo, Ngày đến hạn và Ngày cập nhật gần nhất.
  * Tự động nhận diện công việc đã quá hạn dựa trên ngày đến hạn và ngày hệ thống.
* **Chỉnh sửa & Cập nhật:**
  * Cho phép sửa đổi nội dung, mức độ ưu tiên, trạng thái, gia hạn ngày đến hạn và cập nhật lại thời gian sửa đổi gần nhất.
  * Đánh dấu hoàn thành nhanh công việc trực tiếp từ danh sách hoặc màn hình chi tiết.
* **Xóa công việc:**
  * Xóa đơn lẻ từng công việc có dialog xác nhận tránh thao tác nhầm.
  * Xóa toàn bộ công việc của tài khoản hiện tại trong màn hình Cài đặt.

### 📊 1.3. Trang chủ & Thống kê Tổng quan
* **Hiển thị ngày tháng:** Định dạng ngày tháng năm Tiếng Việt theo thời gian thực (VD: *"Thứ Sáu, 24 tháng 10, 2025"*).
* **Bảng thống kê:** Tổng số công việc, số công việc Chưa thực hiện, Đang thực hiện, Đã hoàn thành và Quá hạn.
* **Danh sách rút gọn:**
  * **5 công việc sắp đến hạn:** Sắp xếp theo ngày đến hạn tăng dần.
  * **5 công việc gần đây:** Sắp xếp theo ngày tạo mới nhất.
* **Xử lý giao diện trống (Empty State):** Thông báo trực quan khi chưa có công việc nào trong danh sách.

### 🎨 1.4. Giao diện & Trải nghiệm (UI/UX)
* Thanh điều hướng điều hướng nhanh (Custom Navigation Bar): Chuyển đổi linh hoạt giữa **Trang chủ**, **Danh sách công việc**, và **Cài đặt**.
* Hệ thống màu sắc phân loại độ ưu tiên và trạng thái rõ ràng (Xanh dương, Cam, Xanh lá, Đỏ).
* Thiết kế hỗ trợ tràn viền (**Edge-to-Edge**).

---

## 🛠️ 2. Công Nghệ & Kiến Trúc Sử Dụng

| Thành phần | Công nghệ / Thư viện |
| :--- | :--- |
| **Ngôn ngữ** | Java (JDK 11+) |
| **Giao diện (UI)** | Native XML Layouts, Material Design Components (`MaterialButton`, `TextInputEditText`, `CardView`...) |
| **Lưu trữ dữ liệu** | SQLite Database (`SQLiteOpenHelper`), `SharedPreferences` |
| **Kiến trúc dữ liệu** | DAO Pattern (`CongViecDAO`, `NguoiDungDAO`), Model Data Binding |
| **Tương thích Android** | Android SDK 24+ (Android 7.0 trở lên), Edge-to-Edge Enabled |

---

## 🚀 3. Nhược Điểm & Hướng Cải Thiện Trong Tương Lai

### 🔒 3.1. Bảo mật & Xác thực
* ⚠️ **Nhược điểm:** Mật khẩu người dùng đang lưu trữ dưới dạng văn bản thuần (Plaintext) trong SQLite Database.
* 🛠️ **Cải thiện:**
  * Mã hóa mật khẩu bằng các thuật toán băm an toàn (BCrypt, Argon2 hoặc SHA-256 với Salt) trước khi lưu vào DB.
  * Tích hợp đăng nhập bằng sinh trắc học (**BiometricPrompt**: Vân tay / Khuôn mặt).
  * Bổ sung tính năng "Đổi mật khẩu" và "Quên mật khẩu".

### 🏗️ 3.2. Kiến trúc & Hiệu năng Code
* ⚠️ **Nhược điểm:**
  * Logic cơ sở dữ liệu và xử lý UI gắn liền trong Activity và Adapter (Monolithic Controller).
  * Danh sách đang sử dụng `ListView` cũ, có thể ảnh hưởng hiệu năng khi số lượng công việc lớn.
  * Sử dụng SQL thuần (`SQLiteOpenHelper`) dễ phát sinh lỗi cú pháp runtime.
* 🛠️ **Cải thiện:**
  * Chuyển đổi sang **Architecture Pattern chuẩn Android**: **MVVM (Model-View-ViewModel)** kết hợp với `LiveData` / `StateFlow` và `Repository Pattern`.
  * Thay thế `SQLiteOpenHelper` bằng **Jetpack Room Database** để quản lý truy vấn compile-time an toàn, bất đồng bộ với Kotlin Coroutines / RxJava.
  * Thay thế `ListView` bằng **RecyclerView** kết hợp `ListAdapter` + `DiffUtil` giúp cuộn mượt mà và tối ưu bộ nhớ.

### 🔔 3.3. Nhắc nhở & Thông báo (Notifications)
* ⚠️ **Nhược điểm:** Ứng dụng chưa có cơ chế thông báo tự động khi công việc đến hạn.
* 🛠️ **Cải thiện:**
  * Sử dụng `AlarmManager` / `WorkManager` kết hợp với `NotificationManager` để gửi thông báo đẩy (Local Notifications) trước thời điểm đến hạn (15 phút, 1 giờ, 1 ngày).

### 🏷️ 3.4. Tính năng Nâng cao & Trải nghiệm Người dùng
* ⚠️ **Nhược điểm:** Chưa có phân loại danh mục công việc, chưa hỗ trợ chế độ tối (Dark Mode) hoàn chỉnh và chưa có đồng bộ đám mây.
* 🛠️ **Cải thiện:**
  * **Danh mục & Nhãn (Categories / Tags):** Phân loại công việc theo chủ đề (Học tập, Việc nhà, Dự án, Cá nhân...).
  * **Đồng bộ Đám mây (Cloud Sync):** Kết nối Firebase Firestore / Realtime Database để đồng bộ dữ liệu giữa nhiều thiết bị.
  * **Widget Màn hình chính (AppWidget / Jetpack Glance):** Đưa danh sách công việc cần làm ra màn hình chính tiện theo dõi.
  * **Chuyển đổi UI sang Jetpack Compose:** Hiện đại hóa giao diện người dùng theo chuẩn mới nhất của Google.

---

## 📁 4. Cấu Trúc Thư Mục Dự Án

```text
com.example.project_quanlycongvieccanhan
├── activity/
│   ├── MainActivity.java             # Màn hình Trang chủ & Thống kê
│   ├── CongViecActivity.java         # Danh sách công việc, tìm kiếm & lọc
│   ├── ThemCongViecActivity.java     # Thêm mới công việc
│   ├── SuaCongViecActivity.java      # Chỉnh sửa công việc
│   ├── ThongTinCongViecActivity.java # Chi tiết công việc
│   ├── CaiDatActivity.java           # Quản lý tài khoản & Cài đặt
│   ├── DangNhapActivity.java         # Màn hình Đăng nhập
│   └── DangKyActivity.java           # Màn hình Đăng ký
├── adapter/
│   └── CongViecAdapter.java          # Custom Adapter cho ListView công việc
├── model/
│   ├── CongViec.java                 # Model đối tượng Công việc
│   ├── NguoiDung.java                # Model đối tượng Người dùng
│   ├── DoUuTien.java                 # Enum Độ ưu tiên (Thấp, Trung bình, Cao)
│   └── TrangThai.java                # Enum Trạng thái (Chưa thực hiện, Đang thực hiện...)
├── sqlite/
│   ├── DBHelper.java                 # Tạo & quản lý bảng SQLite
│   ├── CongViecDAO.java              # Thao tác dữ liệu bảng CongViec
│   └── NguoiDungDAO.java             # Thao tác dữ liệu bảng NguoiDung
└── utility/
    └── SessionManager.java           # Quản lý phiên đăng nhập SharedPreferences
```

---
*\[Android Studio Project\] Bài báo cáo dự án ứng dụng quản lý công việc cá nhân (TaskFlow) cho môn Lập trình thiết bị di động.*
