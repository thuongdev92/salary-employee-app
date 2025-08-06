# Tên ứng dụng : Quản lý lương Nhân Viên

## Mô tả
Ứng dụng console viết bằng java, giúp quản lý danh sách nhân viên và tính lương theo loại nhân viên (Hành chính, Kỹ thuật, Thời vụ)


## Chức năng chính
- thêm, sửa, xóa nhân viên theo ID
- Hiển thị danh sách nhân viên
- Lọc theo loại nhân viên
- Tính lương riêng từng người theo ID
- tính tổng lương toàn bộ công ty

## Kiến trúc chương trình
- `Employee`: Class cha, chưa thông tin cơ bản và biến `salary`
- Các class con: `OfficeStaff`, `Technician`, `PartTimeStaff` - override `salaryCalculation`
- `EmployeeService`: chứa danh sách, xử lý thêm, sửa, xóa, lọc, tính toán
- `EmployeeUtil`: chứa các hàm hỗ trợ nhập dữ liệu, kiểm tra
- `Main`: nhận input từ người dùng và gọi các hàm xử lý

## Cách sử dụng
- Mở file `Main.java`
- Run
- Làm theo menu hướng dẫn hiển thị trên console

## Vấn đề còn gặp phải
- Chưa check kĩ tất cả điều kiện giống 1 project chuyên nghiệp
- Code viết theo logic chạy được nhưng chưa chắc đã là tối ưu nhất có thể
- tính tổng lương toàn công ty đang được lưu vào 1 biến cho mỗi `Object`, nếu tính lương thêm 1 lần nữa sẽ bị ghi đè và mất dữ liệu lần trước
- Xóa nhân viên chưa có xác nhận hành vi

## Bài học rút ra
- Hiểu rõ đóng gói, trừu tượng, kế thừa và đa hình trong java, có thể mở rộng tốt.
- Hiểu về bản chất `throw`, `try-catch`
- hiểu về bản chất `Iterator`, `for-each`, `for`
- Biết cách sử dụng Class<?> nhưng chưa thể đi sâu tìm hiểu thêm về gốc rễ
- Biết cách chia lớp rõ ràng giữa `model`, `service`, `main`
- Biết cách dùng `instanceof`, `clazz.isInstance`, xử lý dữ liệu đầu vào
- Rèn luyện khả năng tư duy thiết kế và xử lý lỗi

## 📈 Hướng phát triển tiếp theo
- Thêm chức năng lưu và đọc dữ liệu từ file
- Tách UI khỏi `main`, chuyển thành controller riêng
- Viết lại bằng Spring Boot sau này