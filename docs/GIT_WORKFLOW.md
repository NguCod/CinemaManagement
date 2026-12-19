# 🌿 Quy trình Git và Quản lý Nhánh (Git Workflow)

Nhóm áp dụng quy trình nhánh chuẩn để quản lý mã nguồn chung:

## 1. Các nhánh chính
- **`main`**: Nhánh sản phẩm ổn định cuối cùng (chỉ merge khi đã kiểm thử kỹ).
- **`develop`**: Nhánh tích hợp chính giữa các thành viên.

## 2. Nhánh tính năng cá nhân (Feature Branches)
Mỗi thành viên làm việc trên nhánh riêng của mình:
- Lân: `feature/movie`
- Quốc: `feature/showtime`
- Hùng: `feature/booking`
- Khải: `feature/booking-management`
- Tú: `feature/statistics`

## 3. Các bước làm việc hàng ngày

### Bước 1: Cập nhật code mới nhất từ nhánh `develop`
```bash
git switch develop
git pull origin develop
```

### Bước 2: Tạo và chuyển sang nhánh cá nhân của bạn
```bash
# Ví dụ của Lân:
git switch -c feature/movie
```

### Bước 3: Viết code và commit thường xuyên
```bash
git add .
git commit -m "feat(movie): implement add and update movie dialog"
```

### Bước 4: Push nhánh lên GitHub
```bash
git push -u origin feature/movie
```

### Bước 5: Tạo Pull Request (PR)
- Lên GitHub, tạo PR từ nhánh `feature/movie` vào nhánh `develop`.
- Cùng nhóm xem xét (review) code trước khi bấm **Merge**.
