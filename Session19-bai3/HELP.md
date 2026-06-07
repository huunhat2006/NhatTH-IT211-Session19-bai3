Phân tích
Đánh giá cơ chế hiện tại

 hệ thống chỉ lưu Refresh Token và khi người dùng đăng xuất sẽ xóa đúng token được gửi lên.
Cách làm này hoạt động với một thiết bị nhưng chưa phù hợp khi người dùng đăng nhập trên nhiều thiết bị.

Ví dụ người dùng đăng nhập trên điện thoại và máy tính bảng. Khi đăng xuất trên điện thoại,
Refresh Token trên máy tính bảng vẫn còn hiệu lực và có thể tiếp tục tạo Access Token mới.

Hạn chế của hệ thống hiện tại
Không phân biệt được Refresh Token thuộc thiết bị nào.
Không hỗ trợ đăng xuất tất cả thiết bị.
Khó kiểm soát các phiên làm việc đang hoạt động.
Refresh Token hết hạn vẫn tồn tại trong database.
Dữ liệu token tăng dần theo thời gian gây lãng phí tài nguyên.
Giải pháp cải tiến

Bổ sung trường deviceId cho mỗi Refresh Token.

Mỗi lần đăng nhập:
Sinh một deviceId mới hoặc nhận từ client.
Refresh Token được gắn với đúng thiết bị đó.

Hệ thống hỗ trợ:
Logout thiết bị hiện tại thông qua deviceId.
Logout toàn bộ thiết bị thông qua userId.
Tự động xóa Refresh Token hết hạn định kỳ.