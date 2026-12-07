package controller; // khai báo package controller chứa lớp điều khiển luồng xử lý

import java.util.ArrayList; // dùng danh sách động ArrayList để lưu các hình
import java.util.List; // giao diện danh sách chuẩn trong Java
import model.Circle; // lớp mô hình hình tròn
import model.Rectangle; // lớp mô hình hình chữ nhật
import model.Shape; // lớp cơ sở hoặc giao diện chung cho các hình
import model.Triangle; // lớp mô hình hình tam giác
import view.ShapeView; // lớp giao diện nhập xuất dữ liệu hình học

// Lớp điều khiển chính, kết nối dữ liệu hình học (model) và giao diện hiển thị (view)
public class Controller {

    private final List<Shape> list; // danh sách lưu trữ các đối tượng hình đã tạo
    private final ShapeView view; // đối tượng xử lý nhập liệu và hiển thị kết quả

    // khởi tạo controller với view được truyền vào và danh sách hình rỗng
    public Controller(ShapeView view) {
        this.list = new ArrayList<>(); // cấp phát danh sách lưu hình
        this.view = view; // gán đối tượng view
    }

    // nhập thông tin, tạo và thêm các hình (chữ nhật, tròn, tam giác) vào danh sách
    public void add() {
        view.showHeader(); // hiển thị tiêu đề chức năng

        // nhập chiều rộng, chiều dài và khởi tạo đối tượng hình chữ nhật
        double width = view.inputRectangleWidth();
        double length = view.inputRectangleLength(width);
        Shape rectangle = new Rectangle(width, length);

        // nhập bán kính và khởi tạo đối tượng hình tròn
        double radius = view.inputCircleRadius();
        Shape circle = new Circle(radius);

        double sideA; // cạnh A của tam giác
        double sideB; // cạnh B của tam giác
        double sideC; // cạnh C của tam giác
        boolean isTriangle; // cờ kiểm tra ba cạnh có tạo thành tam giác hợp lệ hay không

        // lặp lại cho đến khi nhập đủ 3 cạnh thỏa mãn bất đẳng thức tam giác
        do {
            sideA = view.inputTriangleSide("A"); // nhập cạnh A
            sideB = view.inputTriangleSide("B"); // nhập cạnh B
            sideC = view.inputTriangleSide("C"); // nhập cạnh C

            // kiểm tra tổng hai cạnh bất kỳ phải lớn hơn cạnh còn lại
            isTriangle = sideA + sideB > sideC && sideA + sideC > sideB && sideB + sideC > sideA;

            // thông báo lỗi nếu ba cạnh không tạo thành tam giác
            if (!isTriangle) {
                view.displayMessage("Sum of two side must be more than side remaining! Try again");
            }
        } while (!isTriangle);

        Shape triangle = new Triangle(sideA, sideB, sideC); // khởi tạo đối tượng hình tam giác hợp lệ

        // thêm các hình vừa tạo vào danh sách quản lý
        list.add(rectangle);
        list.add(circle);
        list.add(triangle);
    }

    // hiển thị toàn bộ danh sách các hình đã lưu qua view
    public void display() {
        view.displayShapes(list);
    }
}