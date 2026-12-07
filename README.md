# Bài Tập 08 (Mục 2, 3, 4) — CRUD RESTful API, Swagger 3 & jQuery AJAX

## 1. Thông tin sinh viên
- **Họ và tên:** Nguyễn Thanh Tâm
- **MSSV:** 24133052
- **Trường:** Đại học Sư Phạm Kỹ Thuật TP.HCM (HCMUTE) — Khoa Công Nghệ Thông Tin
- **Giảng viên hướng dẫn:** ThS. Nguyễn Hữu Trung

---

## 2. Các chức năng đã hoàn thành
1. **RESTful API Category & Product (Mục 2):**
   - `CategoryAPIController` (`/api/category`):
     - `GET /api/category` (hỗ trợ `?keyword=` tìm kiếm)
     - `POST /api/category/getCategory` (lấy theo `id`)
     - `POST /api/category/addCategory` (thêm mới kèm upload file `icon`)
     - `PUT /api/category/updateCategory` (cập nhật, giữ ảnh cũ nếu không chọn ảnh mới)
     - `DELETE /api/category/deleteCategory` (xóa theo `categoryId`)
   - `ProductApiController` (`/api/product`):
     - `GET /api/product` (hỗ trợ `?keyword=` tìm kiếm)
     - `POST /api/product/getProduct` (lấy theo `id`)
     - `POST /api/product/addProduct` (thêm mới kèm upload file `imageFile`)
     - `PUT /api/product/updateProduct` (cập nhật, giữ ảnh cũ nếu không chọn ảnh mới)
     - `DELETE /api/product/deleteProduct` (xóa theo `productId`)
   - Lưu file upload bằng `IStorageService` (`FileSystemStorageServiceImpl`) vào thư mục `uploads/` và cấu hình hiển thị qua `/uploads/**`.
   - Chuẩn hóa JSON trả về bằng class `Response(status, message, body)`.

2. **Tài liệu & Test API với Swagger 3 (Mục 3):**
   - Tích hợp `springdoc-openapi-starter-webmvc-ui` (OpenAPI 3 / Swagger 3).
   - Giảng viên có thể test trực tiếp toàn bộ API (`Try it out` -> `Execute`, hỗ trợ upload file) tại giao diện Swagger UI.

3. **Giao diện jQuery AJAX CRUD (Mục 4):**
   - Render danh sách, tìm kiếm, thêm, sửa, xóa qua `$.ajax` / `$.getJSON` và Bootstrap 5 Modal (không load lại trang) cho cả **Category** và **Product**, có xem trước hình ảnh khi upload.

---

## 3. Hướng dẫn chạy & kiểm tra nhanh cho Giảng viên

### Cách chạy ứng dụng
Mở terminal tại thư mục gốc của project và chạy:
```bash
mvn spring-boot:run
```
*(Hoặc Import vào Spring Tool Suite / IntelliJ dưới dạng Maven Project và chạy file `Bt8RestApiApplication.java`.)*

### Đường dẫn kiểm tra trên trình duyệt
- **Giao diện AJAX Category:** http://localhost:8082/admin/categories
- **Giao diện AJAX Product:** http://localhost:8082/admin/products
- **Swagger 3 UI (Test API):** http://localhost:8082/swagger-ui.html
- **H2 Database Console:** http://localhost:8082/h2-console
  - JDBC URL: `jdbc:h2:mem:bt8restdb` | User: `sa` | Password: `123`

### Ghi chú về Database
- Project mặc định dùng **H2 In-Memory Database** và tự động nạp sẵn **5 Category + 8 Product** kèm hình ảnh thật (`DataInitializer.java`) để giảng viên chạy là kiểm tra được ngay mà không cần cài đặt SQL Server.
- Nếu muốn kết nối SQL Server local, chỉ cần bỏ comment phần cấu hình SQL Server trong `src/main/resources/application.properties`.

---

## 4. Hướng dẫn kiểm tra từng tính năng (Step-by-Step)

### A. Kiểm tra qua giao diện Web AJAX (Không load lại trang)
1. **CRUD Category (`/admin/categories`):**
   - **Xem & Tìm kiếm:** Danh sách 5 danh mục tự động tải qua `GET /api/category`. Nhập từ khóa vào ô tìm kiếm rồi bấm **Tìm** (bấm **Xóa lọc** để reset).
   - **Thêm mới:** Bấm nút **Thêm Category (AJAX)** -> nhập tên danh mục -> chọn file ảnh (xem trước ảnh tự động hiển thị) -> bấm **Thêm mới**.
   - **Sửa:** Bấm nút icon bút chì (vàng) ở dòng cần sửa -> chỉnh tên hoặc chọn ảnh mới -> bấm **Cập nhật**.
   - **Xóa:** Bấm nút icon thùng rác (đỏ) -> xác nhận **OK** để xóa.
2. **CRUD Product (`/admin/products`):**
   - Tương tự Category: bấm **Thêm Product (AJAX)** -> nhập tên, chọn danh mục, đơn giá, số lượng, giảm giá, chọn ảnh -> bấm **Lưu sản phẩm**.
   - Bấm nút sửa/xóa ở từng dòng để kiểm tra cập nhật và xóa sản phẩm qua `PUT /api/product/updateProduct` và `DELETE /api/product/deleteProduct`.

### B. Kiểm tra qua Swagger 3 UI (`/swagger-ui.html`)
1. Mở http://localhost:8082/swagger-ui.html.
2. Chọn nhóm **Category API** hoặc **Product API** -> mở rộng endpoint cần test (ví dụ `GET /api/category` hoặc `POST /api/category/addCategory`).
3. Bấm **Try it out** -> điền tham số (hoặc chọn file ảnh ở ô `icon` / `imageFile`) -> bấm **Execute** để xem mã HTTP `200 OK` và JSON `Response(status, message, body)` trả về.
