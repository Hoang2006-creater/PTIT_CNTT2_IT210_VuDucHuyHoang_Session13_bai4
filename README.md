HQL (Hibernate Query Language): Truy vấn dựa trên Entity và thuộc tính Java, không phụ thuộc vào tên bảng/cột trong DB. Ví dụ: from Medicine m where m.expiryDate < :today.

Native Query (SQL thuần): Truy vấn trực tiếp trên bảng/cột DB. Ví dụ: SELECT * FROM medicines WHERE expiry_date < ?.

Ưu điểm của HQL:

Khi đổi tên bảng/cột trong DB, chỉ cần cập nhật ánh xạ trong Entity, HQL vẫn chạy bình thường.

Giúp mã nguồn an toàn hơn và ít phụ thuộc vào cấu hình DB.

Hỗ trợ truyền tham số bằng :paramName, tránh SQL Injection.