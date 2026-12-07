package main; // khai báo package main chứa điểm khởi chạy chương trình

import controller.Controller; // nhập lớp điều khiển Controller
import view.ShapeView; // nhập lớp giao diện ShapeView

// Lớp chính khởi tạo các thành phần và chạy luồng nhập - hiển thị hình học
public class Main {

    // điểm bắt đầu của ứng dụng
    public static void main(String[] args) {
        ShapeView view = new ShapeView(); // tạo đối tượng giao diện nhập xuất
        Controller controller = new Controller(view); // tạo đối tượng điều khiển và gắn với view
        controller.add(); // thực hiện nhập dữ liệu và thêm các hình vào danh sách
        controller.display(); // hiển thị thông tin các hình đã lưu
    }
}