Để xây dựng RESTful API chuẩn trong Spring Boot, chúng ta cần sự phối hợp của bộ ba sau:

@RestController: Là sự kết hợp giữa @Controller và @ResponseBody. Nó đánh dấu lớp này là một nơi xử lý các yêu cầu web, và quan trọng nhất là mọi dữ liệu trả về từ các phương thức sẽ được tự động chuyển đổi thành JSON thay vì tìm kiếm một trang HTML (view).

@RequestBody: Đóng vai trò là "người phiên dịch". Khi Mobile App gửi một gói tin JSON lên, @RequestBody sẽ đọc luồng dữ liệu đó và ánh xạ (mapping) vào một đối tượng Java (DTO). Nếu không có nó, Spring sẽ không biết lấy dữ liệu từ thân (body) của HTTP Request ở đâu.

ResponseEntity: Đây là một công cụ mạnh mẽ để điều khiển phản hồi HTTP. Nó cho phép chúng ta không chỉ trả về dữ liệu (JSON body) mà còn cả HTTP Status Code (như 201 Created, 401 Unauthorized, 409 Conflict) và các Header cần thiết, giúp Client hiểu chính xác chuyện gì đang xảy ra ở Server.