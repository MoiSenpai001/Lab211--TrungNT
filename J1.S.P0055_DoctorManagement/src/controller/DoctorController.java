package controller;

import model.Doctor; // dùng để tạo và thao tác với đối tượng bác sĩ
import java.util.Map; // dùng để nhận danh sách bác sĩ từ lớp dịch vụ
import model.DoctorService; // dùng để gọi các chức năng xử lý dữ liệu bác sĩ
import view.DoctorView; // dùng để nhập liệu và hiển thị thông tin ra console

// Lớp điều phối luồng hoạt động giữa giao diện (View) và xử lý nghiệp vụ (Service)
public class DoctorController {

    private DoctorService doctorService; // đối tượng xử lý logic dữ liệu bác sĩ
    private DoctorView view; // đối tượng quản lý giao diện nhập xuất console

    // khởi tạo các thành phần dịch vụ và giao diện
    public DoctorController() {
        doctorService = new DoctorService();
        view = new DoctorView();
    }

    // khởi tạo menu và chạy vòng lặp xử lý lựa chọn của người dùng
    public void run() {
        // thêm các mục chức năng vào menu hiển thị
        view.addItem("Add Doctor");
        view.addItem("Update Doctor");
        view.addItem("Delete Doctor");
        view.addItem("Search Doctor");
        view.addItem("Display All Doctors");
        view.addItem("Exit");

        int choice; // lưu lựa chọn chức năng của người dùng

        // lặp lại việc hiển thị menu và thực thi chức năng cho đến khi chọn thoát (6)
        do {
            view.showMenu(); // hiển thị danh sách menu ra màn hình
            choice = view.getChoice(); // đọc lựa chọn hợp lệ từ người dùng
            switch (choice) {
                case 1:
                    addDoctor(); // thực hiện thêm bác sĩ mới
                    break;
                case 2:
                    updateDoctor(); // thực hiện cập nhật thông tin bác sĩ
                    break;
                case 3:
                    deleteDoctor(); // thực hiện xóa bác sĩ
                    break;
                case 4:
                    searchDoctor(); // thực hiện tìm kiếm bác sĩ
                    break;
                case 5:
                    displayAllDoctors(); // hiển thị toàn bộ danh sách bác sĩ
                    break;
                case 6:
                    System.out.println("Exiting program..."); // thông báo kết thúc chương trình
                    break;
            }
        } while (choice != 6);
    }

    // thu thập thông tin từ người dùng và thêm bác sĩ mới vào hệ thống
    public void addDoctor() {
        String code = view.getCode(); // nhập mã bác sĩ
        String name = view.getName(); // nhập tên bác sĩ
        String specialization = view.getSpecialization(); // nhập chuyên khoa
        int availability = view.getAvailability(); // nhập số lượng lịch trống
        Doctor doctor = new Doctor(code, name, specialization, availability); // tạo đối tượng bác sĩ mới

        try {
            doctorService.addDoctor(doctor); // gọi dịch vụ lưu bác sĩ vào danh sách
            view.setMess("Doctor added successfully: " + doctor); // thiết lập thông báo thành công
            view.displayMessages(); // in thông báo thành công ra màn hình
        } catch (Exception e) {
            view.setError(e.getMessage()); // lấy nội dung lỗi (trùng mã)
            view.displayErrorMessages(); // in thông báo lỗi ra màn hình
        }
    }

    // kiểm tra mã bác sĩ, hiển thị thông tin cũ và cập nhật thông tin mới
    public void updateDoctor() {
        String code = view.getCode(); // nhập mã bác sĩ cần sửa

        // kiểm tra xem mã bác sĩ có tồn tại trong danh sách không
        if (!doctorService.getDoctorMap().containsKey(code)) {
            view.setError("Doctor code doesn’t exist."); // thiết lập thông báo lỗi không tìm thấy
            view.displayErrorMessages(); // hiển thị lỗi ra màn hình
            return; // kết thúc hàm sớm nếu mã không tồn tại
        }

        // hiển thị thông tin hiện tại của bác sĩ trước khi cập nhật
        view.setMess("Before update: " + doctorService.getDoctorMap().get(code));
        view.displayMessages();
        view.setMess("ENTER NEW INFO:");
        view.displayMessages();

        // đọc các thông tin mới từ người dùng
        String name = view.getName();
        String specialization = view.getSpecialization();
        int availability = view.getAvailability();

        try {
            doctorService.updateDoctor(code, name, specialization, availability); // thực hiện cập nhật dữ liệu
            view.setMess("Doctor updated successfully!"); // thiết lập thông báo thành công
            view.displayMessages(); // in thông báo ra màn hình
        } catch (Exception e) {
            view.setError(e.getMessage()); // thiết lập thông báo lỗi nếu có ngoại lệ
            view.displayErrorMessages(); // in lỗi ra màn hình
        }
    }

    // yêu cầu nhập mã bác sĩ và xóa khỏi danh sách
    public void deleteDoctor() {
        String code = view.getCode(); // nhập mã bác sĩ cần xóa

        try {
            doctorService.deleteDoctor(code); // gọi dịch vụ xóa bác sĩ
            view.setMess("Doctor deleted successfully!"); // thiết lập thông báo xóa thành công
            view.displayMessages(); // hiển thị thông báo
        } catch (Exception e) {
            view.setError(e.getMessage()); // thiết lập thông báo lỗi nếu mã không tồn tại
            view.displayErrorMessages(); // hiển thị lỗi
        }
    }

    // tìm kiếm bác sĩ theo từ khóa nhập vào và hiển thị kết quả dưới dạng bảng
    public void searchDoctor() {
        String input = view.getKeySearch(); // nhập từ khóa tìm kiếm
        Map<String, Doctor> result = doctorService.searchDoctor(input); // lấy danh sách bác sĩ khớp từ khóa

        // kiểm tra xem có tìm thấy kết quả nào không
        if (result.isEmpty()) {
            view.setError("No matching doctors found."); // thông báo không tìm thấy bác sĩ phù hợp
            view.displayErrorMessages();
        } else {
            renderDoctorTable(result); // định dạng và hiển thị danh sách kết quả tìm được
        }
    }

    // hiển thị toàn bộ danh sách bác sĩ hiện có trong hệ thống
    public void displayAllDoctors() {
        // kiểm tra danh sách có đang rỗng hay không
        if (doctorService.isEmpty()) {
            view.setError("List is empty!"); // thông báo danh sách trống
            view.displayErrorMessages();
            return; // thoát hàm nếu không có dữ liệu
        }
        renderDoctorTable(doctorService.getDoctorMap()); // định dạng và hiển thị toàn bộ danh sách
    }

    // định dạng dữ liệu danh sách bác sĩ thành các cột thẳng hàng và gửi sang View hiển thị
    private void renderDoctorTable(Map<String, Doctor> targetMap) {
        // tạo dòng tiêu đề bảng với độ rộng cố định cho từng cột
        String strHeader = String.format("%-10s %-20s %-20s %-10s", "Code", "Name", "Specialization", "Availability");
        view.setHeader(strHeader); // truyền tiêu đề sang View

        StringBuilder body = new StringBuilder(); // bộ đệm chuỗi để ghép các dòng dữ liệu bác sĩ

        // duyệt qua từng bác sĩ và định dạng thông tin theo đúng độ rộng cột
        for (Doctor doctor : targetMap.values()) {
            body.append(String.format("%-10s %-20s %-20s %-10s\n", doctor.getCode(), doctor.getName(),
                    doctor.getSpecialization(), doctor.getAvailability()));
        }

        view.setBody(body.toString()); // truyền nội dung bảng sang View
        view.displayDoctors(); // hiển thị toàn bộ bảng ra console
    }
}
