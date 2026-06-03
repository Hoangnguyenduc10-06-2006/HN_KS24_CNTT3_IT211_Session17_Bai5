Phần 1 - Phân tích logic chiến lược phân quyền
Để xây dựng một hệ thống bảo mật vững chắc cho Game Arcade, việc kết hợp Phân quyền dựa trên URL (URL-based Authorization) và Phân quyền cấp phương thức (Method-level Authorization) là giải pháp "phòng thủ chiều sâu" (Defense in Depth) tối ưu nhất.

1. Phân quyền dựa trên URL (requestMatchers trong SecurityConfig)
   Ngữ cảnh áp dụng: Áp dụng cho các nhóm API có cấu trúc đường dẫn rõ ràng, mang tính chất diện rộng như /api/v1/admin/, /api/v1/moderator/, hoặc các endpoint công khai /api/v1/public/.

Lý do lựa chọn: Đây là lớp phòng thủ vòng ngoài (Bộ lọc - Filter Chain). Nó giúp chặn đứng các request trái phép ngay khi vừa chạm vào hệ thống mà chưa cần kích hoạt các logic nghiệp vụ sâu hơn bên trong Controller. Việc này giúp tiết kiệm tài nguyên CPU/Memory và tăng hiệu năng xử lý đáng kể.

2. Phân quyền cấp phương thức (@PreAuthorize, @Secured tại Controller)
   Ngữ cảnh áp dụng: Áp dụng cho các tính năng đặc thù, các API chia sẻ chung endpoint nhưng khác biệt hành vi dựa trên dữ liệu đầu vào (Ví dụ: Player chỉ được sửa bình luận của chính mình, còn Moderator được sửa mọi bình luận).

Lý do lựa chọn: Đây là lớp phòng thủ vòng trong. Bằng cách sử dụng SpEL (Spring Expression Language), @PreAuthorize cho phép kiểm tra điều kiện động, ràng buộc logic quyền hạn trực tiếp với tham số truyền vào (#id, #userId). Điều này mang lại sự linh hoạt tuyệt đối mà cấu hình URL tĩnh bên ngoài không thể làm được.

Chiến lược kết hợp tối ưu:
Dùng URL-based để cấu hình phân quyền tổng quan theo tiền tố (Prefix) của API nhằm gom nhóm bảo mật một cách tường minh.

Dùng Method-level để tinh chỉnh các quy tắc nghiệp vụ chi tiết, quản lý dữ liệu động ở các endpoint dùng chung.