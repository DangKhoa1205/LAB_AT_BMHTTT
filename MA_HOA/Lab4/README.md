# LAB 4 – DIFFIE-HELLMAN VÀ TCP SOCKET

## 1. Thông tin sinh viên

- **Họ và tên:** Lê Nguyễn Đăng Khoa
- **MSSV:** 1150070021
- **Lớp:** 11_ĐH_TMĐT
- **Tên project:** LAB4_DHSocket

## 2. Giới thiệu

LAB 4 thực hành trao đổi khóa Diffie-Hellman, mã hóa và giải mã dữ liệu, truyền thông qua TCP Socket bằng Java và lưu lịch sử hoạt động vào cơ sở dữ liệu SQL Server.

Chương trình được xây dựng bằng Java Swing trên Apache NetBeans, gồm các giao diện chức năng và Menu chính để người dùng thao tác.

## 3. Công nghệ sử dụng

- Ngôn ngữ lập trình: Java (JDK 17).
- IDE: Apache NetBeans.
- Công cụ quản lý project: Maven.
- Giao diện: Java Swing.
- Cơ sở dữ liệu: Microsoft SQL Server.
- Kết nối cơ sở dữ liệu: JDBC.
- Truyền thông mạng: TCP Socket.
- Thuật toán: Diffie-Hellman, DES và AES-GCM.

## 4. Các chức năng đã thực hiện

### 4.1. Trao đổi khóa Diffie-Hellman

- Tạo khóa cho Alice và Bob.
- Hiển thị thông tin khóa công khai.
- Trao đổi khóa và tính toán khóa bí mật chung.
- Tạo khóa DES từ khóa bí mật.
- Mã hóa và giải mã dữ liệu bằng DES.

### 4.2. TCP Socket

- Khởi động và dừng TCP Server.
- Kết nối TCP Client đến Server.
- Gửi và nhận thông điệp giữa Client và Server.
- Mã hóa và giải mã thông điệp bằng AES-GCM.
- Hiển thị thông tin trao đổi dữ liệu.
- Ngắt kết nối và kết nối lại.

### 4.3. Kết nối SQL Server

- Kiểm tra kết nối cơ sở dữ liệu.
- Lưu lịch sử các thao tác của chương trình.
- Hiển thị danh sách lịch sử hoạt động.
- Truy vấn và thống kê số lượng sự kiện.

### 4.4. Menu chính

Menu gồm 7 chức năng:

1. 4.1 Alice.
2. 4.1 Bob.
3. 4.1 DESCS.
4. 4.2 Socket Server.
5. 4.2 Socket Client.
6. Kết nối SQL Server.
7. Xem lịch sử.

## 5. Hướng dẫn cài đặt và chạy chương trình

### Bước 1. Chuẩn bị môi trường

Cài đặt:

- JDK 17.
- Apache NetBeans.
- Microsoft SQL Server.
- SQL Server Management Studio (SSMS).

### Bước 2. Chuẩn bị cơ sở dữ liệu

1. Mở SQL Server Management Studio.
2. Kết nối đến SQL Server.
3. Tạo cơ sở dữ liệu `LAB4_DHSocket` và bảng `dbo.EventHistory` theo script SQL của bài thực hành.
4. Cấu hình thông tin kết nối cơ sở dữ liệu trong chương trình.

### Bước 3. Mở project

1. Mở Apache NetBeans.
2. Chọn **File → Open Project**.
3. Chọn thư mục `LAB4_DHSocket`.
4. Chờ Maven tải và kiểm tra các thư viện.
5. Chọn **Clean and Build** để biên dịch project.

### Bước 4. Chạy chương trình

1. Nhấn `F6` để chạy project.
2. Giao diện `frm_Menu` xuất hiện.
3. Chọn **Kết nối SQL Server** và kiểm tra kết nối.
4. Chọn chức năng cần thực hiện từ Menu chính.

## 6. Hướng dẫn sử dụng

### Trao đổi khóa và mã hóa DES

1. Mở giao diện Alice và Bob.
2. Tạo khóa cho hai bên.
3. Trao đổi thông tin khóa công khai.
4. Tính khóa bí mật chung.
5. Tạo khóa DES.
6. Mở giao diện DESCS để thực hiện mã hóa và giải mã.

### Truyền thông TCP Socket

1. Mở **4.2 Socket Server**.
2. Nhấn **Start** để khởi động Server tại cổng `12345`.
3. Mở **4.2 Socket Client**.
4. Nhập địa chỉ Server `127.0.0.1` và cổng `12345`.
5. Nhấn **Connect**.
6. Nhập thông điệp và nhấn **Send**.
7. Kiểm tra dữ liệu nhận được tại Server.
8. Nhấn **Disconnect** và **Stop** khi kết thúc.

### Xem lịch sử hoạt động

1. Mở chức năng **Xem lịch sử**.
2. Kiểm tra các sự kiện được ghi nhận.
3. Có thể truy vấn trực tiếp bảng `dbo.EventHistory` trong SSMS.

## 7. Kết quả kiểm thử

Chương trình đã được kiểm thử với các trường hợp:

- Tạo khóa Diffie-Hellman và tính khóa bí mật chung.
- Mã hóa và giải mã dữ liệu.
- Khởi động TCP Server.
- Kết nối TCP Client thành công.
- Gửi và nhận thông điệp tiếng Việt.
- Ngắt kết nối và kết nối lại.
- Xử lý trường hợp Client kết nối khi Server chưa khởi động.
- Kiểm tra lịch sử hoạt động trong SQL Server.
- Mở các giao diện chức năng từ Menu chính.

**Kết quả:** Các chức năng chính đã chạy và kiểm thử thành công trên môi trường thực hành.

## 8. Kết luận

LAB 4 đã thực hiện thành công quy trình trao đổi khóa Diffie-Hellman, mã hóa và giải mã dữ liệu, truyền thông qua TCP Socket và lưu lịch sử hoạt động trong SQL Server.

Thông qua bài thực hành, sinh viên hiểu rõ hơn về cơ chế trao đổi khóa, ứng dụng thuật toán mã hóa trong truyền thông mạng và cách xây dựng chương trình Java kết hợp cơ sở dữ liệu.

**Ghi chú:** Chương trình đã kiểm thử trên một máy tính sử dụng địa chỉ localhost. Phần chạy thử trên hai máy tính hoặc máy ảo chưa được thực hiện.
