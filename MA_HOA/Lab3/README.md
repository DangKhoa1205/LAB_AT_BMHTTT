# LAB 3 – MÃ HÓA KHÓA CÔNG KHAI

## 1. Thông tin sinh viên

- **Họ và tên:** Lê Nguyễn Đăng Khoa
- **MSSV:** 1150070021
- **Lớp:** 11_ĐH_TMĐT
- **Tên project:** LAB3_MaHoaKhoaCongKhai
- **Ngôn ngữ lập trình:** Java
- **Công cụ phát triển:** Apache NetBeans
- **Cơ sở dữ liệu:** Microsoft SQL Server

## 2. Giới thiệu

LAB 3 – Mã hóa khóa công khai là bài thực hành xây dựng chương trình mã hóa, giải mã và xác minh chữ ký số bằng Java, sử dụng giao diện Java Swing.

Chương trình triển khai các thuật toán RSA, ECC, hệ mã lai RSA kết hợp AES-GCM và chữ ký số ECDSA. Đồng thời, chương trình tích hợp kết nối SQL Server để hỗ trợ lưu trữ và tra cứu lịch sử thực hiện.

## 3. Nội dung thực hiện

### 3.1. Thuật toán RSA Console

- Xây dựng chương trình mã hóa và giải mã RSA trên Console.
- Thực hiện kiểm thử với khóa RSA 2048 bit và 3072 bit.
- Kiểm tra giới hạn độ dài dữ liệu được mã hóa.
- Ghi nhận và so sánh kết quả thực hiện.

### 3.2. Thuật toán RSA Swing

- Xây dựng giao diện mã hóa và giải mã RSA bằng Java Swing.
- Hỗ trợ tạo cặp khóa công khai và khóa riêng.
- Thực hiện mã hóa và giải mã thông điệp.
- Kiểm tra kết quả khôi phục dữ liệu ban đầu.

### 3.3. Thuật toán ECC

- Xây dựng chức năng mã hóa và giải mã sử dụng ECC.
- Sử dụng ECDH kết hợp HKDF và AES-GCM.
- Hỗ trợ tạo, lưu và nạp cặp khóa.
- Kiểm tra khả năng giải mã chính xác và phát hiện trường hợp sử dụng sai khóa.

### 3.4. Hệ mã lai RSA + AES

- Xây dựng chức năng mã hóa và giải mã dữ liệu bằng RSA kết hợp AES-GCM.
- Sử dụng RSA để bảo vệ khóa AES và AES-GCM để mã hóa nội dung.
- Hỗ trợ mã hóa văn bản dài trên 1000 ký tự.
- Kiểm tra khả năng phát hiện bản mã bị thay đổi.
- Hỗ trợ lưu và nạp cặp khóa RSA.

### 3.5. Chữ ký số ECDSA

- Xây dựng chức năng tạo và xác minh chữ ký số ECDSA.
- Sử dụng thuật toán SHA256withECDSA.
- Hỗ trợ tạo, lưu và nạp cặp khóa.
- Kiểm tra chữ ký hợp lệ (VALID) và không hợp lệ (INVALID).
- Kiểm tra xác minh chữ ký bằng khóa công khai và ký bằng khóa riêng.

### 3.6. Kết nối SQL Server

- Thiết lập kết nối giữa ứng dụng Java và SQL Server.
- Sử dụng cơ sở dữ liệu `LAB3_MaHoaKhoaCongKhai`.
- Kiểm tra kết nối và hỗ trợ lưu trữ lịch sử thao tác.

### 3.7. Lịch sử thực hiện

- Lưu thông tin thuật toán, thao tác, độ dài dữ liệu, trạng thái và thời gian thực hiện.
- Hiển thị lịch sử từ cơ sở dữ liệu SQL Server.
- Hỗ trợ làm mới và tra cứu lịch sử.
- Thực hiện truy vấn thống kê số lần thao tác theo thuật toán.

### 3.8. Menu chính

- Xây dựng giao diện Menu bằng Java Swing.
- Cho phép mở các form RSA, ECC, RSA + AES, ECDSA, kết nối SQL Server và xem lịch sử.
- Hỗ trợ điều hướng giữa các chức năng của chương trình.

## 4. Công nghệ sử dụng

- Java
- Java Swing
- Apache NetBeans
- Apache Maven
- Microsoft SQL Server
- SQL Server Management Studio (SSMS)
- JDBC
- Java Cryptography Architecture (JCA)
- Thư viện Microsoft SQL Server JDBC được khai báo trong `pom.xml`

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
3. Chọn thư mục `LAB3_MaHoaKhoaCongKhai`.
4. Chờ Maven tải các thư viện cần thiết.

### Bước 4: Chuẩn bị cơ sở dữ liệu

1. Mở SQL Server Management Studio.
2. Kết nối đến SQL Server.
3. Mở và thực thi các file `.sql` trong repository theo thứ tự phù hợp.
4. Kiểm tra cấu hình kết nối SQL Server.
5. Đảm bảo cơ sở dữ liệu `LAB3_MaHoaKhoaCongKhai` và bảng `History` đã được tạo.

### Bước 5: Chạy chương trình

1. Mở project trong NetBeans.
2. Chọn **Clean and Build** để biên dịch.
3. Thiết lập Main Class là `week_03.frm_Menu` nếu cần.
4. Nhấn **Run Project (F6)**.
5. Tại Menu chính, chọn chức năng muốn thực hiện.
6. Đối với bài RSA Console, mở `RSADemo.java` và chọn **Run File**.

## 6. Kiểm thử chương trình

Các nội dung kiểm thử gồm:

- Kiểm tra RSA Console với khóa 2048 bit và 3072 bit.
- Kiểm tra mã hóa và giải mã thông điệp `HELLO RSA`.
- Kiểm tra mã hóa và giải mã ECC với thông điệp `HELLO ECC`.
- Kiểm tra giải mã ECC khi sử dụng sai khóa.
- Kiểm tra chức năng lưu và nạp cặp khóa.
- Kiểm tra mã hóa văn bản dài trên 1000 ký tự bằng RSA + AES.
- Kiểm tra khả năng phát hiện bản mã bị thay đổi.
- Kiểm tra chữ ký ECDSA hợp lệ (VALID) và không hợp lệ (INVALID).
- Kiểm tra xác minh chữ ký khi chỉ có khóa công khai.
- Kiểm tra kết nối SQL Server và ghi lịch sử thực hiện.
- Kiểm tra truy vấn lịch sử và thống kê bằng SSMS.
- Kiểm tra điều hướng từ Menu chính đến các form chức năng.

Các hình ảnh minh chứng và giải thích kết quả được trình bày trong báo cáo thực hành LAB 3.

## 7. Kết luận

Bài thực hành giúp tìm hiểu nguyên lý hoạt động và cách triển khai các thuật toán mã hóa khóa công khai, hệ mã lai và chữ ký số bằng Java. Thông qua việc xây dựng giao diện Java Swing và tích hợp SQL Server, chương trình hỗ trợ thực hành tạo khóa, mã hóa, giải mã, ký số, xác minh chữ ký và quản lý lịch sử thực hiện.

Kết quả kiểm thử cho thấy các chức năng chính hoạt động theo yêu cầu, đồng thời giúp làm rõ vai trò của khóa công khai, khóa riêng, tính bảo mật và tính toàn vẹn của dữ liệu.

Project tập trung vào các nội dung thực hành của LAB 3, bao gồm RSA, ECC, RSA + AES, ECDSA và tích hợp SQL Server.

---

**Sinh viên thực hiện:** Lê Nguyễn Đăng Khoa – 1150070021
