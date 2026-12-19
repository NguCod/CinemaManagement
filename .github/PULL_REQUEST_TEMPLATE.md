---
name: Pull Request
description: Tạo Pull Request chuẩn cho đồ án nhóm Cinema Management.
title: "[PR] "
labels: ["enhancement", "review-needed"]
assignees: []
body:
  - type: checkboxes
    id: checklist
    attributes:
      label: Kiểm tra trước khi tạo Pull Request
      description: Đảm bảo bạn đã tuân thủ các quy tắc của nhóm.
      options:
        - label: Đã chạy thành công và biên dịch không lỗi trên NetBeans / Maven (`mvn clean compile`).
          required: true
        - label: Đã kiểm tra không làm ảnh hưởng đến các chức năng của thành viên khác.
          required: true
        - label: Không commit file cấu hình cá nhân hoặc mật khẩu database.
          required: true
  - type: textarea
    id: description
    attributes:
      label: Mô tả thay đổi
      description: Nêu rõ các chức năng bạn đã thêm hoặc sửa trên nhánh này.
      placeholder: Ví dụ: Hoàn thành giao diện MoviePanel và thêm phương thức insertMovie trong MovieDAO.
    validations:
      required: true
