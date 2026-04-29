Phần A – Phân tích & đề xuất
Input (từ Controller → Service)
categoryName (String)
discountPercentage (double)
Output (Service trả về)
Số lượng sản phẩm đã cập nhật
Hoặc Exception / message lỗi
2 giải pháp Spring Data JPA
Giải pháp 1: Load toàn bộ + Dirty Checking
Query findByCategoryAndStatus("ACTIVE")
Load ~50.000 sản phẩm vào RAM
Loop cập nhật newPrice
saveAll()

Ưu:
Dễ code
Có thể trigger Entity Listener / Business logic

Nhược:
Tốn RAM lớn
Chậm khi dữ liệu lớn
Dễ OutOfMemory
Giải pháp 2: Bulk Update (@Modifying + @Query)
Update trực tiếp DB
Không load entity vào RAM

Ví dụ:
UPDATE Product p SET p.price = p.price - (...) WHERE p.category = :category AND p.status = 'ACTIVE'

Ưu:
Rất nhanh
Không tốn RAM
Phù hợp 50.000+ records

Nhược:
Bỏ qua Persistence Context
Không trigger entity lifecycle
Phần B – So sánh
Tiêu chí	Giải pháp 1	Giải pháp 2
RAM	Rất cao	Thấp
Tốc độ	Chậm	Nhanh
SQL	Nhiều (50k update)	1 câu lệnh
Đồng bộ Hibernate	Có	Không
Phù hợp 50k data	
Kết luận

 Chọn Giải pháp 2 (Bulk Update)

Vì:
50.000 sản phẩm → không thể load RAM
Yêu cầu hiệu năng cao (Black Friday)
Phần C – Thiết kế luồng xử lý
Luồng Service
Nhận input từ Controller
Kiểm tra discount:
< 0 hoặc > 100 → throw Exception
Query kiểm tra số lượng sản phẩm ACTIVE theo category
Nếu = 0 → báo “Không tìm thấy sản phẩm nào để cập nhật”
Gọi Repository update bulk
Trả về số bản ghi đã update