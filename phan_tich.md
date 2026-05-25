Phân tích: Xác định cấp độ Log (Log Levels)

1. **Trường hợp Thành công (Áp dụng mã VIP) -> Dùng `INFO`**
    - **Lý do:** Đây là luồng hoạt động bình thường (happy path) của hệ thống. Dùng `INFO` để ghi nhận lại các cột mốc quan trọng (như giao dịch thành công, luồng xử lý hoàn tất) nhằm phục vụ cho việc thống kê hoặc đối soát sau này.

2. **Trường hợp Lỗi nghiệp vụ (Mã hết hạn / Nhập sai) -> Dùng `WARN`**
    - **Lý do:** Đây là lỗi do yếu tố bên ngoài (người dùng thao tác sai, dữ liệu không hợp lệ), **không phải do hệ thống bị hỏng**. Server vẫn hoạt động bình thường. Dùng `WARN` (Cảnh báo) để báo hiệu một tình huống không mong muốn nhưng hệ thống vẫn tự xử lý được. Lỗi này sếp và dev không cần phải thức dậy giữa đêm để sửa.

3. **Trường hợp Lỗi hệ thống (Mất kết nối DB / Lỗi logic code) -> Dùng `ERROR`**
    - **Lý do:** Đây là sự cố nghiêm trọng khiến chức năng không thể hoàn thành (ví dụ: sập database, NullPointerException). Dùng `ERROR` để hệ thống giám sát có thể bắt được và ngay lập tức gửi cảnh báo (báo động đỏ) cho đội ngũ Dev/Ops vào xử lý khẩn cấp.