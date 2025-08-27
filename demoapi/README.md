# Demo API Java (đa luồng + retry)

Dự án Java nhỏ gọi API công khai (https://jsonplaceholder.typicode.com) với các tính năng:
- Gọi nhiều endpoint song song (ExecutorService)
- Timeout và Retry (backoff lũy thừa)
- In JSON đẹp (pretty-print) không dùng thư viện ngoài

## Cấu trúc chính
- `Main.java`: Parse tham số, tạo job song song, in kết quả
- `ApiService.java`: Bao bọc HTTP GET + retry/timeout
- `HttpClientUtil.java`: Thực thi HttpURLConnection GET, header, timeout
- `RetryPolicy.java`: Hàm chạy kèm retry với backoff
- `JsonUtils.java`: Pretty-print JSON đơn giản

## Chạy trên IntelliJ IDEA
1. Mở project `javanew` trong IntelliJ.
2. Mở file `demoapi/src/Main.java`, bấm Run để chạy nhanh (mặc định gọi 3 endpoint `/todos/1`, `/posts/1`, `/users/1`).
3. Muốn truyền tham số:
   - Vào Run > Edit Configurations... > Program arguments, nhập ví dụ: `--parallel 3 posts todos users`

Các tham số hỗ trợ:
- `--base <url>`: Base URL (mặc định: `https://jsonplaceholder.typicode.com`)
- `--timeout <ms>`: Timeout mỗi request (mặc định: 5000)
- `--retries <n>`: Số lần retry khi lỗi (mặc định: 2)
- `--parallel <n>`: Số luồng chạy song song (mặc định: 3)
- Đối số thường: endpoint/path hoặc alias (posts|todos|users|comments). Ví dụ: `posts` tương đương `/posts/1`.

Ví dụ cấu hình:
- `--parallel 4 --retries 3 posts todos users comments`
- `--base https://jsonplaceholder.typicode.com --timeout 8000 /posts/5 /users/2`

## Ghi chú
- Mã sử dụng `HttpURLConnection` có cảnh báo deprecated tùy phiên bản JDK, nhưng vẫn chạy bình thường.
- Không dùng thư viện ngoài để giữ dự án đơn giản; có thể thay bằng `java.net.http.HttpClient` nếu dùng JDK 11+.

