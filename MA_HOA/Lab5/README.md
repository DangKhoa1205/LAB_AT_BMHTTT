# LAB 5 – HÀM BĂM VÀ CHỨNG CHỈ SỐ

## 1. Thông tin sinh viên

- **Họ và tên:** Lê Nguyễn Đăng Khoa
- **MSSV:** 1150070021
- **Lớp:** 11_ĐH_TMĐT
- **Bài thực hành:** LAB 5 – Hàm băm

## 2. Giới thiệu

Bài thực hành xây dựng ứng dụng Java Swing nhằm tìm hiểu và thực hiện các thuật toán hàm băm MD5, SHA, kiểm tra tính toàn vẹn tệp tin bằng SHA-256 và tạo chứng chỉ số X.509 tự ký bằng RSA.

Chương trình sử dụng SQL Server để lưu trữ lịch sử băm và thông tin chứng chỉ đã tạo.

## 3. Công nghệ sử dụng

- Ngôn ngữ: Java 17
- IDE: Apache NetBeans
- Công cụ quản lý dự án: Maven
- Giao diện: Java Swing
- Cơ sở dữ liệu: Microsoft SQL Server
- Công cụ quản lý CSDL: SQL Server Management Studio
- Thư viện: Microsoft JDBC Driver, BouncyCastle

## 4. Các chức năng đã thực hiện

### Bài 5.1 – MD5

- Nhập chuỗi văn bản.
- Tính giá trị băm MD5.
- Hiển thị kết quả dưới dạng HEX.
- Lưu lịch sử băm vào SQL Server.

### Bài 5.2 – SHA

- Thực hiện các thuật toán SHA-1, SHA-256 và SHA-512.
- Hiển thị kết quả băm.
- Kiểm tra kết quả bằng dữ liệu chuẩn.
- Lưu lịch sử băm vào SQL Server.

### Bài 5.3 – Kiểm tra tính toàn vẹn tệp tin

- Chọn tệp tin từ máy tính.
- Tính giá trị SHA-256 của tệp.
- Lưu giá trị băm vào tệp `.sha256`.
- Kiểm tra tính toàn vẹn của tệp.
- Hiển thị MATCH khi nội dung không thay đổi và MISMATCH khi nội dung bị chỉnh sửa.

### Bài 5.4 – Chứng chỉ X.509

- Tạo chứng chỉ X.509 tự ký.
- Sử dụng RSA 2048 bit và SHA256withRSA.
- Hiển thị thông tin chứng chỉ.
- Xuất chứng chỉ theo định dạng PEM.
- Lưu lịch sử chứng chỉ vào SQL Server.

### Chức năng bổ sung

- Kết nối và kiểm tra SQL Server.
- Xem lịch sử băm.
- Menu chính để truy cập các chức năng.

**Ghi chú:** Không thực hiện Bài 5.5 – BCrypt vì đây là bài tập nâng cao.

## 5. Hướng dẫn cài đặt

1. Cài đặt JDK 17 và Apache NetBeans.
2. Cài đặt Microsoft SQL Server và SSMS.
3. Mở project `LAB5_HamBam` trong NetBeans.
4. Kiểm tra các thư viện Maven trong `pom.xml`.
5. Tạo cơ sở dữ liệu `LAB5_HamBam` bằng các script SQL của bài thực hành.
6. Cấu hình kết nối SQL Server phù hợp với máy tính.
7. Thực hiện Clean and Build để biên dịch chương trình.

## 6. Hướng dẫn sử dụng

1. Mở project bằng Apache NetBeans.
2. Chạy `week_05.frm_Menu`.
3. Chọn **Kết nối SQL Server** để kiểm tra kết nối.
4. Chọn chức năng cần thực hiện: MD5, SHA, File Hash hoặc Chứng chỉ X.509.
5. Nhập dữ liệu và thực hiện các thao tác trên giao diện.
6. Chọn **Xem lịch sử băm** để kiểm tra dữ liệu đã lưu.

## 7. Kết quả đạt được

- Hoàn thành bốn bài thực hành chính.
- Chương trình biên dịch và chạy thành công.
- Các thuật toán băm trả về kết quả đúng với dữ liệu kiểm thử.
- Phát hiện được sự thay đổi nội dung tệp thông qua SHA-256.
- Tạo và lưu được chứng chỉ X.509 tự ký.
- Kết nối và lưu trữ dữ liệu trong SQL Server.
- Xây dựng giao diện menu chính để quản lý các chức năng.

