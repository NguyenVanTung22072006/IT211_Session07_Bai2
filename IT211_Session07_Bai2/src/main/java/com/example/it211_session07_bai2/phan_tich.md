# Phân tích vấn đề

Trong AOP, @Before Advice chỉ được thực thi trước phương thức gốc,
nhưng nó không có quyền kiểm soát luồng chạy của method.

Nếu chỉ dùng System.out.println() để in cảnh báo thì chương trình
vẫn tiếp tục thực thi phương thức gốc bình thường.

Ví dụ:

@Before(...)
public void verifyUser() {
System.out.println("Từ chối truy cập");
}

=> Sau khi in log xong, method addProduct() vẫn tiếp tục chạy.

Để chặn hoàn toàn việc thực thi phương thức gốc, cần phải ném ra
một Exception.

Khi RuntimeException được ném ra:

- Luồng chương trình bị ngắt ngay lập tức.
- Method gốc sẽ không được thực thi.
- Đây là cách đúng để xử lý phân quyền bằng AOP.