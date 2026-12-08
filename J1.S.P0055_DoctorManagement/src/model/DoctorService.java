/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author Tuan Tran
 */
public class DoctorService {
    private Map<String, Doctor> doctorMap;

    public DoctorService() {
        this.doctorMap = new HashMap<>();
    }

    public Map<String, Doctor> getDoctorMap() {
        return doctorMap;
    }

    public void addDoctor(Doctor doctor) throws Exception {
        if (doctorMap.containsKey(doctor.getCode())) {
            throw new Exception("Doctor code [" + doctor.getCode() + "] is duplicate.");
        }
        doctorMap.put(doctor.getCode(), doctor);
    }

    public void updateDoctor(String code, String name, String specialization, int availability) throws Exception {
        if (!doctorMap.containsKey(code)) {
            throw new Exception("Doctor code doesn’t exist.");
        }
        Doctor newDoctor = new Doctor(code, name, specialization, availability);
        doctorMap.put(code, newDoctor);
    }

    public void deleteDoctor(String code) throws Exception {
        if (!doctorMap.containsKey(code)) {
            throw new Exception("Doctor code doesn’t exist.");
        }
        doctorMap.remove(code);
    }

    public Map<String, Doctor> searchDoctor(String input) {
        Map<String, Doctor> result = new HashMap<>();
        for (Doctor doctor : doctorMap.values()) {
            if (doctor.getCode().toLowerCase().contains(input.toLowerCase())
                    || doctor.getName().toLowerCase().contains(input.toLowerCase())
                    || doctor.getSpecialization().toLowerCase().contains(input.toLowerCase())) {
                result.put(doctor.getCode(), doctor);
            }
        }
        return result;
    }
    
    public boolean isEmpty() {
        return doctorMap.isEmpty();
    }
}
package model;

import java.util.HashMap; // dùng để khởi tạo cấu trúc lưu trữ dạng cặp khóa - giá trị
import java.util.Map; // dùng để khai báo kiểu dữ liệu ánh xạ quản lý danh sách bác sĩ

// Lớp xử lý nghiệp vụ và quản lý dữ liệu bác sĩ
public class DoctorService {
    private Map<String, Doctor> doctorMap; // lưu trữ danh sách bác sĩ với khóa là mã bác sĩ (code)

    // khởi tạo danh sách bác sĩ rỗng
    public DoctorService() {
        this.doctorMap = new HashMap<>();
    }

    // trả về toàn bộ bản đồ danh sách bác sĩ hiện có
    public Map<String, Doctor> getDoctorMap() {
        return doctorMap;
    }

    // thêm một bác sĩ mới vào danh sách, ném ngoại lệ nếu mã bác sĩ đã tồn tại
    public void addDoctor(Doctor doctor) throws Exception {
        // kiểm tra xem mã bác sĩ đã có trong danh sách chưa
        if (doctorMap.containsKey(doctor.getCode())) {
            throw new Exception("Doctor code [" + doctor.getCode() + "] is duplicate."); // báo lỗi trùng mã
        }
        doctorMap.put(doctor.getCode(), doctor); // thêm bác sĩ mới vào danh sách
    }

    // cập nhật thông tin bác sĩ theo mã code, ném ngoại lệ nếu không tìm thấy mã
    public void updateDoctor(String code, String name, String specialization, int availability) throws Exception {
        // kiểm tra xem mã bác sĩ có tồn tại trong danh sách không
        if (!doctorMap.containsKey(code)) {
            throw new Exception("Doctor code doesn’t exist."); // báo lỗi không tồn tại mã
        }
        Doctor newDoctor = new Doctor(code, name, specialization, availability); // tạo đối tượng bác sĩ với thông tin mới
        doctorMap.put(code, newDoctor); // ghi đè thông tin mới vào mã bác sĩ cũ
    }

    // xóa bác sĩ khỏi danh sách theo mã code, ném ngoại lệ nếu không tìm thấy mã
    public void deleteDoctor(String code) throws Exception {
        // kiểm tra xem mã bác sĩ có tồn tại trong danh sách không
        if (!doctorMap.containsKey(code)) {
            throw new Exception("Doctor code doesn’t exist."); // báo lỗi không tồn tại mã
        }
        doctorMap.remove(code); // xóa bác sĩ có mã tương ứng khỏi danh sách
    }

    // tìm kiếm bác sĩ theo từ khóa (khớp một phần trên mã, tên hoặc chuyên khoa, không phân biệt hoa thường)
    public Map<String, Doctor> searchDoctor(String input) {
        Map<String, Doctor> result = new HashMap<>(); // lưu trữ danh sách bác sĩ tìm thấy

        // duyệt qua tất cả các bác sĩ hiện có trong danh sách
        for (Doctor doctor : doctorMap.values()) {
            // kiểm tra từ khóa có xuất hiện trong mã, tên hoặc chuyên khoa không
            if (doctor.getCode().toLowerCase().contains(input.toLowerCase())
                    || doctor.getName().toLowerCase().contains(input.toLowerCase())
                    || doctor.getSpecialization().toLowerCase().contains(input.toLowerCase())) {
                result.put(doctor.getCode(), doctor); // đưa bác sĩ khớp điều kiện vào danh sách kết quả
            }
        }

        return result; // trả về danh sách kết quả tìm kiếm
    }

    // kiểm tra xem danh sách bác sĩ có đang trống hay không
    public boolean isEmpty() {
        return doctorMap.isEmpty();
    }
}
}