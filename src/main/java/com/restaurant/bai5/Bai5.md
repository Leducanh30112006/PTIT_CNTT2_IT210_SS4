Báo cáo phân tích
Về "Bẫy dữ liệu ép kiểu"
Khi nhân viên gõ nhầm ID là chữ (ví dụ /orders/t), Spring Boot sẽ ném ra lỗi MethodArgumentTypeMismatchException. Thay vì để hệ thống hiện trang lỗi trắng hoặc mã lỗi 400 khó hiểu, mình đã sử dụng @ExceptionHandler. Phương thức này giống như một "lưới lọc" chuyên dụng, tự động bắt lấy lỗi ép kiểu và trả về một thông báo tiếng Việt thân thiện, giúp nhân viên biết chính xác họ cần sửa gì mà không làm ứng dụng bị crash.

Về tính Idempotent (Tính lặp lại)
Đây là câu trả lời cho vấn đề mạng chập chờn của nhà hàng:

Tại sao DELETE (Hủy đơn) lại an toàn?
Trong REST, phương thức DELETE có tính Idempotent. Nghĩa là dù bạn thực hiện 1 lần hay 10 lần liên tiếp với cùng một ID, kết quả cuối cùng vẫn như nhau: đơn hàng đó biến mất khỏi hệ thống. Lần bấm đầu tiên đơn sẽ bị xóa, các lần bấm sau hệ thống chỉ đơn giản là xác nhận đơn đó không còn nữa. Dữ liệu không bị sai lệch.

Tại sao POST (Tạo đơn) lại rủi ro?
Phương thức POST không có tính Idempotent. Mỗi lần nhân viên bấm "Lưu đơn" và Request gửi đi thành công, Server sẽ hiểu đó là một yêu cầu tạo mới hoàn toàn. Nếu bấm 3 lần do lag, hệ thống sẽ cố gắng tạo ra 3 bản ghi khác nhau trong Database (dù nội dung giống hệt), dẫn đến việc dư thừa dữ liệu rác và sai lệch doanh thu.