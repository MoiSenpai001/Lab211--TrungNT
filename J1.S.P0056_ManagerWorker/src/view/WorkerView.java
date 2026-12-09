package view; // khai báo package chứa lớp giao diện

import java.text.SimpleDateFormat; // dùng để định dạng ngày tháng khi hiển thị
import java.util.List; // dùng giao diện List cho danh sách truyền vào
import model.SalaryHistory; // nhập lớp SalaryHistory để hiển thị lịch sử lương
import model.Worker; // nhập lớp Worker để nhập và hiển thị thông tin công nhân
import utils.Validator; // nhập lớp Validator để kiểm tra dữ liệu nhập

// Lớp giao diện hiển thị menu, kết quả và nhận dữ liệu nhập từ người dùng
public class WorkerView {

    // hiển thị menu chức năng và lấy lựa chọn hợp lệ (1-5)
    public int showMenuAndGetChoice() {
        return Validator.getInt("======== Worker Management =========\n" // tiêu đề menu
                + "1.\tAdd Worker\n" // tùy chọn 1: thêm công nhân
                + "2.\tUp salary\n" // tùy chọn 2: tăng lương
                + "3.\tDown salary\n" // tùy chọn 3: giảm lương
                + "4.\tDisplay Information salary\n" // tùy chọn 4: xem lịch sử lương
                + "5.\tExit\n" // tùy chọn 5: thoát chương trình
                + "Enter your choice: ", // lời nhắc nhập lựa chọn
                "Just 1 -> 5", "Invalid!", 1, 5); // chỉ nhận số nguyên từ 1 đến 5
    }

    // tạo và nhập thông tin cho một công nhân mới
    public Worker inputWorker() {
        Worker worker = new Worker(); // khởi tạo đối tượng Worker rỗng
        worker.input(); // gọi hàm nhập từng thông tin cho công nhân
        return worker; // trả về đối tượng Worker vừa nhập
    }

    // nhập mã công nhân và chuẩn hóa sang chữ hoa
    public String inputWorkerId() {
        return Validator.getString("Enter id: ", "Invalid!", "[Ww]\\d+").toUpperCase(); // nhập mã dạng W/w + số rồi chuyển chữ hoa
    }

    // nhập số tiền cần tăng hoặc giảm lương (> 0)
    public double inputSalaryAmount() {
        return Validator.getDouble("Enter Salary: ", "salary must be > 0", "Invalid!",
                Double.MIN_VALUE, Double.MAX_VALUE); // kiểm tra số tiền phải lớn hơn 0
    }

    // hiển thị bảng lịch sử điều chỉnh lương kèm thông tin công nhân
    public void displayHistory(List<SalaryHistory> histories, List<Worker> workers) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy"); // tạo bộ định dạng ngày dd/MM/yyyy
        StringBuilder str = new StringBuilder(); // dùng StringBuilder để nối chuỗi hiệu quả
        str.append(String.format("%7s%10s%10s%10s%10s%15s\n", "Code", "Name", "Age", "Salary", "Status", "Date")); // thêm dòng tiêu đề bảng

        for (SalaryHistory history : histories) { // duyệt qua từng bản ghi lịch sử lương
            Worker worker = findWorkerById(workers, history.getWorkerID()); // tìm công nhân tương ứng theo mã
            if (worker != null) { // nếu tìm thấy công nhân thì ghép thông tin vào bảng
                str.append(String.format("%7s%10s%10d%10.0f%10s%15s\n",
                        history.getWorkerID(), // mã công nhân
                        worker.getName(), // tên công nhân
                        worker.getAge(), // tuổi công nhân
                        history.getSalaryUpdate(), // mức lương sau cập nhật
                        history.getStatus(), // trạng thái UP/DOWN
                        dateFormat.format(history.getDate()))); // ngày thay đổi lương đã định dạng
            }
        }
        System.out.println(str); // in toàn bộ bảng lịch sử ra màn hình
    }

    // hiển thị danh sách thông tin các công nhân
    public void displayWorkers(List<Worker> workers) {
        StringBuilder str = new StringBuilder(); // dùng StringBuilder để ghép danh sách công nhân
        str.append(String.format("%7s%10s%10s%10s%15s\n", "Code", "Name", "Age", "Salary", "workLocation")); // thêm dòng tiêu đề bảng
        for (Worker w : workers) { // duyệt từng công nhân trong danh sách
            str.append(w); // nối chuỗi toString() của từng công nhân
        }
        System.out.println(str); // in toàn bộ danh sách công nhân ra màn hình
    }

    // in thông báo ra màn hình console
    public void displayMessage(String message) {
        System.out.println(message); // xuất chuỗi thông báo ra console
    }

    // tìm công nhân theo mã trong danh sách (không phân biệt hoa thường)
    private Worker findWorkerById(List<Worker> workers, String id) {
        for (Worker w : workers) { // duyệt qua từng công nhân
            if (w.getId().equalsIgnoreCase(id)) { // kiểm tra trùng mã không phân biệt hoa thường
                return w; // trả về công nhân tìm thấy
            }
        }
        return null; // trả về null nếu không tìm thấy
    }
}