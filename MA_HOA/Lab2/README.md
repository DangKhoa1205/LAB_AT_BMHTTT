# LAB 2 – MÃ HÓA ĐỐI XỨNG HIỆN ĐẠI

## 1. Thông tin sinh viên

- **Họ và tên:** Lê Nguyễn Đăng Khoa
- **MSSV:** 1150070021
- **Lớp:** 11_ĐH_TMĐT
- **Tên project:** LAB2_MaHoaHienDai
- **Ngôn ngữ lập trình:** Java
- **Công cụ phát triển:** Apache NetBeans
- **Cơ sở dữ liệu:** Microsoft SQL Server

## 2. Giới thiệu

LAB 2 – Mã hóa đối xứng hiện đại là bài thực hành xây dựng chương trình mã hóa và giải mã dữ liệu bằng Java, sử dụng giao diện Java Swing.

Chương trình triển khai các thuật toán mã hóa DES, TripleDES, AES, RC4 và Twofish, đồng thời tích hợp kết nối SQL Server để hỗ trợ lưu trữ và tra cứu lịch sử thực hiện.

## 3. Nội dung thực hiện

### 3.1. Thuật toán DES
- Thực hiện mã hóa và giải mã dữ liệu bằng DES.
- Kiểm tra kết quả mã hóa và giải mã.

### 3.2. Thuật toán TripleDES
- Thực hiện mã hóa và giải mã bằng TripleDES.
- Kiểm tra khả năng khôi phục dữ liệu ban đầu.

### 3.3. Thuật toán AES
- Xây dựng chức năng mã hóa và giải mã bằng AES.
- Tích hợp chức năng đăng nhập theo nội dung bài thực hành.

### 3.4. Thuật toán RC4
- Thực hiện mã hóa và giải mã bằng RC4.
- Kiểm tra kết quả xử lý dữ liệu.

### 3.5. Thuật toán Twofish
- Thực hiện mã hóa và giải mã bằng Twofish.
- Kiểm tra tính chính xác của dữ liệu sau giải mã.

### 3.6. Kết nối SQL Server
- Thiết lập kết nối giữa ứng dụng Java và SQL Server.
- Sử dụng cơ sở dữ liệu để hỗ trợ các chức năng của chương trình.

### 3.7. Lịch sử thực hiện
- Hiển thị thông tin lịch sử được lưu trong cơ sở dữ liệu.
- Hỗ trợ tra cứu lịch sử thông qua giao diện chương trình.

### 3.8. Menu chính
- Xây dựng giao diện Menu bằng Java Swing.
- Cho phép mở các form DES, TripleDES, AES, RC4, Twofish, kết nối SQL Server và xem lịch sử.

## 4. Công nghệ sử dụng

- Java
- Java Swing
- Apache NetBeans
- Apache Maven
- Microsoft SQL Server
- JDBC
- Các thư viện mã hóa được khai báo trong `pom.xml`

## 5. Hướng dẫn chạy chương trình

### Bước 1: Chuẩn bị môi trường

Cài đặt các công cụ:

- Java JDK
- Apache NetBeans
- Microsoft SQL Server
- SQL Server Management Studio (SSMS)

### Bước 2: Tải mã nguồn

Tải repository về máy bằng chức năng **Code → Download ZIP** trên GitHub và giải nén.

### Bước 3: Mở project

1. Khởi động Apache NetBeans.
2. Chọn **File → Open Project**.
3. Chọn thư mục `LAB2_MaHoaHienDai`.
4. Chờ Maven tải các thư viện cần thiết.

### Bước 4: Chuẩn bị cơ sở dữ liệu

1. Mở SQL Server Management Studio.
2. Kết nối đến SQL Server.
3. Mở và thực thi các file `.sql` trong repository theo thứ tự phù hợp.
4. Kiểm tra thông tin kết nối trong `DbConfig.java` và điều chỉnh theo SQL Server trên máy.

### Bước 5: Chạy chương trình

1. Mở project trong NetBeans.
2. Chọn **Clean and Build** để biên dịch.
3. Thiết lập Main Class là `week_02.frm_Menu` nếu cần.
4. Nhấn **Run Project (F6)**.
5. Tại Menu chính, chọn chức năng muốn thực hiện.

## 6. Kiểm thử chương trình

Các nội dung kiểm thử gồm:

- Kiểm tra chức năng mã hóa và giải mã của từng thuật toán.
- Kiểm tra dữ liệu đầu vào và khóa mã hóa.
- Kiểm tra kết quả giải mã so với dữ liệu ban đầu.
- Kiểm tra kết nối SQL Server.
- Kiểm tra chức năng hiển thị lịch sử.
- Kiểm tra điều hướng từ Menu chính đến các form chức năng.

## 7. Kết luận

Bài thực hành giúp tìm hiểu nguyên lý hoạt động và cách triển khai các thuật toán mã hóa đối xứng bằng Java. Thông qua việc xây dựng giao diện Java Swing và tích hợp SQL Server, chương trình hỗ trợ thực hành mã hóa, giải mã, quản lý dữ liệu và kiểm tra kết quả.

Project tập trung vào các chức năng thực hành chính của LAB 2, không bao gồm các bài tập nâng cao.

---

**Sinh viên thực hiện:** Lê Nguyễn Đăng Khoa – 1150070021
