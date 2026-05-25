1. Áp dụng mã thành công
- Level đúng: INFO
- Vì đây là hành vi hoạt động bình thường của hệ thống.
- Dùng để theo dõi luồng hoạt động.

2. Người dùng nhập mã hết hạn / sai mã
- Level đúng: WARN
- Vì đây không phải lỗi hệ thống.
- Chỉ là lỗi nghiệp vụ hoặc thao tác sai từ phía người dùng.
- Hệ thống vẫn hoạt động bình thường.

3. Mất kết nối Database / lỗi hệ thống
- Level đúng: ERROR
- Vì đây là lỗi nghiêm trọng của hệ thống.
- Có thể ảnh hưởng trực tiếp đến hoạt động Production.
- Dev cần kiểm tra và sửa gấp.
