# LAB 6 - An toàn mạng và giám sát hệ thống

## 1. Thông tin sinh viên

- Họ và tên: Lê Nguyễn Đăng Khoa
- MSSV: 1150070021
- Lớp: 11_ĐH_TMĐT
- Học phần: Thực hành Bảo mật thông tin nâng cao

## 2. Nội dung thực hiện

- Cài đặt Python 3.12.10, Visual Studio Code, Npcap và các thư viện cần thiết.
- Bài 01: Xây dựng Web Server qua ba bậc, xử lý đường dẫn và mã HTTP 200/404.
- Bài 02: Xác định IP và MAC của Gateway bằng giao thức ARP.
- Bài 03: Bắt gói TCP trên loopback và phân tích quá trình bắt tay ba bước TCP.
- Bài 04: Kiểm tra trạng thái cổng mạng trước và sau khi dừng Web Server.
- Bài 05: Bắt gói ICMP, chỉnh sửa payload trên bản sao và tính lại checksum ngoại tuyến.
- Bài 06: Giám sát CPU, RAM, ổ đĩa, bộ đếm mạng và tiến trình; ghi nhật ký và tạo bản tin ngoại tuyến.
- Bài tập mở rộng: Xây dựng giao diện Tkinter kiểm tra cổng và bổ sung thông tin ổ đĩa vào bản tin giám sát.

## 3. Kết quả

- Web Server hoạt động thành công trên cổng 8080.
- Phân biệt được mã trạng thái HTTP 200 và 404.
- Địa chỉ MAC Gateway thu được bằng Scapy trùng khớp với bảng ARP của Windows.
- Bắt được đầy đủ ba gói SYN, SYN-ACK và ACK.
- Cổng 8080 chuyển từ OPEN sang CLOSED sau khi dừng Web Server.
- Bắt thành công các gói Echo Request và Echo Reply.
- Tạo thành công file PCAP gốc và bản sao đã chỉnh sửa, không truyền gói chỉnh sửa lên mạng.
- Thu thập và lưu thành công ba mẫu nhật ký giám sát hệ thống.
- Tạo thành công ba bản tin giám sát ngoại tuyến.
- Giao diện Tkinter hoạt động đúng yêu cầu.
- Bổ sung thành công thông tin Disk vào bản tin giám sát.

**Lưu ý:** Do không truy cập được Telegram, bài thực hành sử dụng phương án ngoại tuyến, chỉ kiểm tra việc tạo bản tin, chưa kiểm chứng gửi và nhận tin nhắn thực tế qua Telegram.
