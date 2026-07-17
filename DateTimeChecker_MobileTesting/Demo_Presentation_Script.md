# BÁO CÁO VÀ HƯỚNG DẪN DEMO: MOBILE TESTING (KIỂM THỬ DI ĐỘNG)

**Project:** DateTimeChecker_MobileTesting
**Ngôn ngữ & Tech Stack:** Java 11, Android SDK, Gradle
**IDE Sử dụng:** Android Studio
**Công cụ kiểm thử chính:** Espresso (UI instrumented testing)

---

## 1. HƯỚNG DẪN SETUP VÀ KHỞI CHẠY (Run & Demo Setup)

*(Lời dẫn: "Thưa thầy, em xin phép demo project Mobile Testing. Ở topic này em kiểm thử logic ngày tháng thông qua giao diện của một ứng dụng Android thật, chạy trên máy ảo (emulator).")*

### 1.1. Cài đặt môi trường
- Mở thư mục `DateTimeChecker_MobileTesting` bằng **Android Studio**.
- Android Studio tự tải: **Android SDK (compileSdk 34)**, **Gradle 8.7**, và các thư viện AndroidX.
- Tạo một **máy ảo (AVD)** trong Device Manager (ví dụ Pixel 6, API 34) hoặc cắm điện thoại thật đã bật USB Debugging.

### 1.2. Khởi chạy Ứng dụng (App)
- Bấm nút **Run (▶)** để cài app lên emulator.
- App có 3 ô nhập **Day / Month / Year**, một nút **Check**, và một dòng kết quả **VALID / INVALID**.

### 1.3. Khởi chạy Kịch bản Kiểm thử
- Có **2 cấp test**:
  - **Local Unit Test** (JVM, không cần máy ảo): mở `src/test/.../DateTimeCheckerTest.java` -> Run. Hoặc terminal: `./gradlew test`.
  - **Espresso UI Test** (cần emulator/thiết bị): mở `src/androidTest/.../DateTimeCheckerEspressoTest.java` -> bấm **Play** cạnh class -> Run. Hoặc terminal: `./gradlew connectedAndroidTest`.

---

## 2. CÔNG CỤ KIỂM THỬ ĐƯỢC ÁP DỤNG (Testing Tools)

1. **Espresso (androidx.test.espresso):**
   - **Mục đích:** Framework kiểm thử UI chính thức của Google cho Android. Nó tự động: tìm view (`onView(withId(...))`), thao tác (`typeText`, `click`), và kiểm chứng (`check(matches(withText(...)))`).
   - **Điểm mạnh:** Có cơ chế **tự đồng bộ (auto-synchronization)** — tự chờ UI rảnh trước khi thao tác, nên test ổn định, ít bị "flaky".
2. **AndroidJUnitRunner + ActivityScenario:**
   - **Mục đích:** Khởi chạy `MainActivity` trong môi trường test và điều khiển vòng đời Activity.
3. **JUnit 5 (local unit test):**
   - **Mục đích:** Chứng minh logic lõi `DateTimeChecker` đúng trước, rồi mới kiểm thử qua giao diện. Đây là mô hình **Testing Pyramid** (nhiều unit test nhanh ở dưới, ít UI test chậm ở trên).

---

## 3. LÝ DO ÁP DỤNG CÁC PHƯƠNG PHÁP TESTING

1. **Vì sao cần Mobile UI Testing:**
   - Logic đúng chưa đủ; người dùng tương tác qua **giao diện**. UI test đảm bảo khi bấm nút Check thì đúng kết quả hiển thị đúng chỗ — kiểm thử cả luồng thật từ input tới output trên thiết bị.
2. **Phân tích Giá trị biên (Boundary Value Analysis):**
   - Test các mốc ranh giới qua UI: `29/2/2024` (năm nhuận - VALID), `29/2/2023` (năm thường - INVALID), `31/4` (tháng 4 chỉ 30 ngày - INVALID), `31/12/2023` (biên trên - VALID).
3. **Phân vùng tương đương (Equivalence Partitioning):**
   - Chia input thành vùng hợp lệ / không hợp lệ, mỗi vùng chọn đại diện để test, giảm số ca mà vẫn phủ tốt.

---

## 4. Ý NGHĨA CÁC THÔNG SỐ TESTING (Test Data & Test Cases)

| Test case | Day | Month | Year | Kỳ vọng | Lý do |
|-----------|-----|-------|------|---------|-------|
| validLeapDay_showsValid | 29 | 2 | 2024 | VALID | Năm nhuận, tháng 2 có 29 ngày |
| nonLeapFeb29_showsInvalid | 29 | 2 | 2023 | INVALID | Năm thường, tháng 2 chỉ 28 ngày |
| april31_showsInvalid | 31 | 4 | 2023 | INVALID | Tháng 4 chỉ có 30 ngày |
| upperBoundary_showsValid | 31 | 12 | 2023 | VALID | Biên trên hợp lệ |

*(Lời dẫn: "Bộ test data này bám sát nghiệp vụ lịch, tập trung vào những chỗ dễ sai nhất.")*

---

## 5. GIẢI THÍCH LUỒNG THỰC THI CODE (Code Flow)

1. **Espresso khởi chạy Activity:** `ActivityScenario.launch(MainActivity.class)` mở màn hình app trên emulator.
2. **Nhập liệu:** `onView(withId(R.id.edtDay)).perform(typeText("29"))` gõ dữ liệu vào từng ô Day/Month/Year.
3. **Kích hoạt:** `onView(withId(R.id.btnCheck)).perform(click())` bấm nút Check.
4. **Xử lý (Production code):** `MainActivity` đọc 3 ô -> gọi `DateTimeChecker.isValidDate(day, month, year)` -> set kết quả `"VALID"` / `"INVALID"` vào `txtResult`.
5. **Kiểm chứng (Assertion):** `onView(withId(R.id.txtResult)).check(matches(withText("VALID")))` xác minh UI hiển thị đúng. Khớp -> Pass, sai -> Fail.

---

## 6. GHI CHÚ QUAN TRỌNG KHI DEMO

- **Bắt buộc phải có máy ảo (emulator) đang chạy hoặc thiết bị thật** thì `connectedAndroidTest` (Espresso) mới chạy. Local unit test thì không cần.
- Lần đầu Gradle sync có thể mất vài phút để tải SDK + dependency. Nên chuẩn bị sẵn trước buổi demo.
- So sánh với các topic khác: cùng chung logic lõi `DateTimeChecker`, chỉ khác **lớp kiểm thử** — ở đây là kiểm thử qua UI của app di động thật.
