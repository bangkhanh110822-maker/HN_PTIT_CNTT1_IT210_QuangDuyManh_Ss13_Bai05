# Kịch bản lỗi LazyInitializationException trong trang Đơn thuốc

## 1) Lỗi sẽ xảy ra khi nào?
Trong Hibernate, trường quan hệ có `fetch = LAZY` (ví dụ: `DonThuoc.chiTietThuocs`) chỉ được nạp khi cần truy cập.
Nếu bạn truy cập danh sách chi tiết thuốc ở View (Thymeleaf) sau khi Session đã đóng, ứng dụng sẽ ném lỗi:

`org.hibernate.LazyInitializationException: failed to lazily initialize a collection ... could not initialize proxy - no Session`

## 2) Ví dụ tình huống gây lỗi
- Controller lấy `DonThuoc` bằng hàm thông thường `findById(id)`.
- Method service kết thúc, transaction đóng -> Session đóng.
- Thymeleaf gọi `${donThuoc.chiTietThuocs}` để render danh sách.
- Hibernate không còn Session để tải collection lazy -> ném `LazyInitializationException`.

## 3) Cách khắc phục đề xuất
### Cách 1 - JOIN FETCH (khuyến nghị)
Nạp luôn collection cần dùng trong transaction service:
- Repository dùng HQL:
  `select distinct d from DonThuoc d left join fetch d.chiTietThuocs where d.id = :id`
- Service gọi hàm này trong `@Transactional(readOnly = true)`.

Ưu điểm: dữ liệu cần cho View đã được nạp đầy đủ, không bị lỗi lazy.

### Cách 2 - DTO mapping
Map entity -> DTO ngay trong service (khi Session còn mở), View chỉ dùng DTO.

Ưu điểm: tách biên giới View và Entity rõ ràng, dễ mở rộng.

### Cách 3 - Hibernate.initialize(...)
Chủ động gọi `Hibernate.initialize(donThuoc.getChiTietThuocs())` trong transaction.

Ưu điểm: nhanh, dễ áp dụng. Nhược điểm: dễ bị bỏ sót nếu có nhiều quan hệ.

## 4) Không nên dùng
- Không nên bật EAGER cho tất cả quan hệ chỉ để "chữa cháy".
- Không nên đưa logic truy cập dữ liệu xuống View.
- Cần hạn chế Open Session In View (OSIV) cho bài toán nghiệp vụ nghiêm túc.

## 5) Trạng thái hiện tại trong bài
Project đã có hàm `findByIdWithChiTiet(...)` dùng `JOIN FETCH` để tránh lỗi lazy khi cần render chi tiết thuốc trên giao diện.

