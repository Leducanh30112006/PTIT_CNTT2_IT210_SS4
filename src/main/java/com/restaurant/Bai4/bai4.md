Bản thiết kế luồng dữ liệu (I/O Design)
Sơ đồ luồng dữ liệu khi người dùng truy cập URL: /bai4/products?category=chay&limit=10

Dữ liệu vào (Input): Từ URL Query String gồm 2 tham số: category (String) và limit (int/Integer).

Xử lý (Controller): * Sử dụng @RequestParam để hứng dữ liệu.

Đẩy dữ liệu vào ModelMap với các key: "cateName", "limitValue", và "statusMsg".

Đầu ra (View): File productList.jsp nhận dữ liệu từ ModelMap và hiển thị qua Expression Language (EL).