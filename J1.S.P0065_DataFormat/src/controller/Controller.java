package controller; // khai báo package chứa lớp điều khiển

import java.util.HashMap; // dùng để nhận kết quả thống kê phần trăm
import java.util.List; // dùng để nhận danh sách sinh viên
import model.MarkCalculator; // nhập lớp xử lý nghiệp vụ tính điểm và phân loại
import model.Student; // nhập lớp Student
import view.StudentView; // nhập lớp giao diện hiển thị và nhập liệu

// Lớp điều khiển luồng xử lý giữa Model (MarkCalculator) và View (StudentView)
public class Controller {

    private final MarkCalculator markCalculator; // đối tượng xử lý dữ liệu sinh viên
    private final StudentView view; // đối tượng giao diện nhập/xuất

    // khởi tạo Controller với MarkCalculator và StudentView
    public Controller() {
        this.markCalculator = new MarkCalculator();
        this.view = new StudentView();
    }

    // thực thi toàn bộ quy trình: nhập sinh viên, phân loại và hiển thị kết quả
    public void execute() {
        createStudents();
        classifyAndDisplay();
    }

    // lặp nhập thông tin các sinh viên cho đến khi người dùng chọn dừng
    public void createStudents() {
        do {
            Student s = view.inputStudent(); // nhận thông tin sinh viên từ giao diện
            markCalculator.add(s.getName(), s.getClassName(), s.getMaths(), s.getChemistry(), s.getPhysics()); // thêm vào danh sách
        } while (view.askContinue()); // hỏi người dùng có nhập tiếp không
    }

    // phân loại sinh viên, hiển thị danh sách và thống kê phần trăm theo loại
    public void classifyAndDisplay() {
        markCalculator.classifyStudents(); // thực hiện phân loại A, B, C, D
        List<Student> students = markCalculator.getStudents(); // lấy danh sách sinh viên đã phân loại
        view.displayStudents(students); // hiển thị thông tin từng sinh viên

        try {
            HashMap<String, Double> stats = markCalculator.getPercentTypeStudent(); // tính phần trăm từng loại
            view.displayClassification(stats); // hiển thị bảng thống kê phần trăm
        } catch (Exception ex) {
            view.displayMessage(ex.getMessage()); // hiển thị thông báo lỗi nếu có
        }
    }
}
