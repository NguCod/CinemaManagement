name: 🐛 Báo cáo lỗi (Bug Report)
description: Báo cáo lỗi khi chạy ứng dụng hoặc kết nối cơ sở dữ liệu.
labels: ["bug"]
body:
  - type: textarea
    id: symptoms
    attributes:
      label: Mô tả lỗi
      description: Lỗi xảy ra khi nào? Triệu chứng ra sao?
    validations:
      required: true
  - type: textarea
    id: stacktrace
    attributes:
      label: Stack Trace / Log lỗi
      description: Dán thông báo lỗi chi tiết từ console.
    validations:
      required: false
