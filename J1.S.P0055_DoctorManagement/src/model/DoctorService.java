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
// Lớp quản lý danh sách và xử lý các nghiệp vụ liên quan đến bác sĩ
public class DoctorService {

    private Map<String, Doctor> doctorMap; // lưu trữ thông tin bác sĩ với khóa (Key) là mã bác sĩ

    // khởi tạo danh sách bác sĩ rỗng
    public DoctorService() {
        this.doctorMap = new HashMap<>();
    }

    // lấy toàn bộ danh sách bác sĩ hiện có
    public Map<String, Doctor> getDoctorMap() {
        return doctorMap;
    }

    // thêm một bác sĩ mới vào hệ thống
    public void addDoctor(Doctor doctor) throws Exception {
        // ném ngoại lệ nếu mã bác sĩ đã tồn tại trong danh sách
        if (doctorMap.containsKey(doctor.getCode())) {
            throw new Exception("Doctor code [" + doctor.getCode() + "] is duplicate.");
        }
        doctorMap.put(doctor.getCode(), doctor); // lưu bác sĩ mới vào Map
    }

    // cập nhật thông tin bác sĩ dựa trên mã code
    public void updateDoctor(String code, String name, String specialization, int availability) throws Exception {
        // ném ngoại lệ nếu không tìm thấy mã bác sĩ cần sửa
        if (!doctorMap.containsKey(code)) {
            throw new Exception("Doctor code doesn’t exist.");
        }
        Doctor newDoctor = new Doctor(code, name, specialization, availability); // tạo đối tượng với thông tin mới
        doctorMap.put(code, newDoctor); // ghi đè dữ liệu mới lên mã bác sĩ cũ
    }

    // xóa một bác sĩ khỏi danh sách theo mã code
    public void deleteDoctor(String code) throws Exception {
        // ném ngoại lệ nếu mã bác sĩ không tồn tại
        if (!doctorMap.containsKey(code)) {
            throw new Exception("Doctor code doesn’t exist.");
        }
        doctorMap.remove(code); // loại bỏ bác sĩ khỏi Map
    }

    // tìm kiếm các bác sĩ có mã, tên hoặc chuyên khoa chứa từ khóa (không phân biệt hoa thường)
    public Map<String, Doctor> searchDoctor(String input) {
        Map<String, Doctor> result = new HashMap<>(); // lưu danh sách bác sĩ khớp điều kiện tìm kiếm

        // duyệt qua từng bác sĩ trong danh sách hiện có
        for (Doctor doctor : doctorMap.values()) {
            // đối chiếu từ khóa với mã, tên và chuyên khoa
            if (doctor.getCode().toLowerCase().contains(input.toLowerCase())
                    || doctor.getName().toLowerCase().contains(input.toLowerCase())
                    || doctor.getSpecialization().toLowerCase().contains(input.toLowerCase())) {
                result.put(doctor.getCode(), doctor); // thêm bác sĩ phù hợp vào kết quả
            }
        }

        return result; // trả về danh sách tìm được
    }

    // kiểm tra xem danh sách bác sĩ có đang trống hay không
    public boolean isEmpty() {
        return doctorMap.isEmpty();
    }
}

