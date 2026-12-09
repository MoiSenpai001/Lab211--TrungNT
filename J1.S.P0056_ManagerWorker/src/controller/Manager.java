package controller; // khai báo package chứa lớp điều khiển

import java.util.ArrayList; // dùng để tạo danh sách động ArrayList
import java.util.Collections; // dùng để sắp xếp danh sách
import java.util.Date; // dùng để lấy ngày giờ hiện tại khi điều chỉnh lương
import java.util.List; // dùng giao diện List cho danh sách
import model.SalaryHistory; // nhập lớp SalaryHistory lưu lịch sử lương
import model.SalaryHistory.SalaryStatus; // nhập enum trạng thái tăng/giảm lương
import model.Worker; // nhập lớp Worker đại diện cho công nhân
import view.WorkerView; // nhập lớp WorkerView để tương tác với người dùng

// Lớp điều khiển quản lý danh sách công nhân và lịch sử điều chỉnh lương
public class Manager {

    private final List<Worker> workers; // danh sách lưu trữ các công nhân
    private final List<SalaryHistory> histories; // danh sách lưu trữ lịch sử thay đổi lương
    private final WorkerView view; // đối tượng giao diện hiển thị và nhập liệu

    // khởi tạo Manager với view truyền vào
    public Manager(WorkerView view) {
        this.histories = new ArrayList<>(); // cấp phát danh sách rỗng cho lịch sử lương
        this.workers = new ArrayList<>(); // cấp phát danh sách rỗng cho công nhân
        this.view = view; // gán đối tượng view được truyền vào
    }

    // kiểm tra xem mã công nhân đã tồn tại trong danh sách hay chưa
    private boolean isExist(String id) {
        return getWorker(id) != null; // trả về true nếu tìm thấy công nhân, ngược lại false
    }

    // tìm và trả về công nhân theo mã (không phân biệt hoa thường)
    private Worker getWorker(String id) {
        for (Worker worker : workers) { // duyệt từng công nhân trong danh sách
            if (worker.getId().equalsIgnoreCase(id)) { // so sánh mã không phân biệt chữ hoa/thường
                return worker; // trả về công nhân nếu khớp mã
            }
        }
        return null; // trả về null nếu không tìm thấy
    }

    // nhập thông tin và thêm công nhân mới vào danh sách
    public void addWorker() throws Exception {
        Worker worker = view.inputWorker(); // gọi view nhập thông tin công nhân mới
        if (isExist(worker.getId())) { // kiểm tra trùng mã công nhân
            throw new Exception("Worker with ID " + worker.getId() + " already exists."); // ném lỗi nếu mã đã tồn tại
        }
        if (!workers.add(worker)) { // thêm công nhân vào danh sách và kiểm tra kết quả
            throw new Exception("Can not add worker!"); // ném lỗi nếu thêm thất bại
        }
        view.displayMessage("Add success: \n" + worker); // thông báo thêm thành công
    }

    // lưu một bản ghi lịch sử thay đổi lương
    public boolean addSalaryHistory(SalaryHistory history) {
        return histories.add(history); // thêm bản ghi vào danh sách lịch sử và trả về kết quả
    }

    // xử lý tăng lương cho công nhân và ghi nhận vào lịch sử
    public void upSalary() throws Exception {
        String code = view.inputWorkerId(); // nhập mã công nhân cần tăng lương
        double amount = view.inputSalaryAmount(); // nhập số tiền tăng thêm
        Worker worker = changeSalary(SalaryStatus.UP, code, amount); // thực hiện tăng lương cho công nhân
        SalaryHistory history = new SalaryHistory(worker.getId(), worker.getSalary(), SalaryStatus.UP, new Date()); // tạo bản ghi lịch sử mới với ngày hiện tại
        if (!addSalaryHistory(history)) { // lưu bản ghi vào danh sách lịch sử
            throw new Exception("Can not up salary!"); // ném lỗi nếu lưu lịch sử thất bại
        }
        view.displayMessage("Up success: \n" + history); // thông báo tăng lương thành công
    }

    // xử lý giảm lương cho công nhân và ghi nhận vào lịch sử
    public void downSalary() throws Exception {
        String code = view.inputWorkerId(); // nhập mã công nhân cần giảm lương
        double amount = view.inputSalaryAmount(); // nhập số tiền cần giảm
        Worker worker = changeSalary(SalaryStatus.DOWN, code, amount); // thực hiện giảm lương cho công nhân
        SalaryHistory history = new SalaryHistory(worker.getId(), worker.getSalary(), SalaryStatus.DOWN, new Date()); // tạo bản ghi lịch sử mới với ngày hiện tại
        if (!addSalaryHistory(history)) { // lưu bản ghi vào danh sách lịch sử
            throw new Exception("Can not down salary!"); // ném lỗi nếu lưu lịch sử thất bại
        }
        view.displayMessage("Down success: \n" + history); // thông báo giảm lương thành công
    }

    // thay đổi lương công nhân theo trạng thái UP hoặc DOWN
    private Worker changeSalary(SalaryStatus status, String code, double amount) throws Exception {
        if (workers.isEmpty()) { // kiểm tra danh sách công nhân có rỗng không
            throw new Exception("List is empty! Can not change salary"); // ném lỗi nếu chưa có công nhân nào
        }
        if (!isExist(code)) { // kiểm tra mã công nhân có tồn tại không
            throw new Exception("Can not found code!"); // ném lỗi nếu không tìm thấy mã
        }
        if (amount <= 0) { // kiểm tra số tiền điều chỉnh có dương không
            throw new Exception("Amount of money must be > 0 "); // ném lỗi nếu số tiền <= 0
        }
        Worker worker = getWorker(code); // lấy đối tượng công nhân theo mã
        switch (status) { // xử lý theo trạng thái tăng hoặc giảm
            case UP:
                worker.setSalary(worker.getSalary() + amount); // cộng thêm tiền vào lương hiện tại
                break; // thoát khỏi switch
            case DOWN:
                if (worker.getSalary() - amount < 0) { // kiểm tra lương sau khi giảm có bị âm không
                    throw new Exception("Can not down " + amount); // ném lỗi nếu vượt quá lương hiện tại
                }
                worker.setSalary(worker.getSalary() - amount); // trừ bớt tiền khỏi lương hiện tại
                break; // thoát khỏi switch
        }
        return worker; // trả về đối tượng công nhân đã cập nhật lương
    }

    // sắp xếp và hiển thị lịch sử thay đổi lương
    public void showHistory() throws Exception {
        if (histories.isEmpty()) { // kiểm tra danh sách lịch sử có rỗng không
            throw new Exception("History Salary is empty!!"); // ném lỗi nếu chưa có lịch sử nào
        }
        Collections.sort(histories); // sắp xếp danh sách lịch sử theo mã công nhân
        view.displayHistory(histories, workers); // gọi view in bảng lịch sử lương
    }

    // hiển thị danh sách công nhân hiện có
    public void showWorker() throws Exception {
        if (workers.isEmpty()) { // kiểm tra danh sách công nhân có rỗng không
            throw new Exception("List Worker is empty!!"); // ném lỗi nếu chưa có công nhân nào
        }
        view.displayWorkers(workers); // gọi view in danh sách công nhân
    }
}