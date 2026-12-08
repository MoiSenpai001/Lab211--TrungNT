package model;

// Lớp đối tượng lưu trữ thông tin của một bác sĩ
public class Doctor {
    private String code; // mã định danh duy nhất của bác sĩ
    private String name; // họ và tên bác sĩ
    private String specialization; // chuyên khoa của bác sĩ
    private int availability; // số lượng lịch trống có thể tiếp nhận bệnh nhân

    // khởi tạo đối tượng bác sĩ với đầy đủ thông tin đầu vào
    public Doctor(String code, String name, String specialization, int availability) {
        setCode(code); // gán mã bác sĩ
        setName(name); // gán tên bác sĩ
        setSpecialization(specialization); // gán chuyên khoa
        setAvailability(availability); // gán số lượng lịch trống
    }

    // trả về mã bác sĩ
    public String getCode() {
        return code;
    }

    // cập nhật mã bác sĩ
    public void setCode(String code) {
        this.code = code;
    }

    // trả về tên bác sĩ
    public String getName() {
        return name;
    }

    // cập nhật tên bác sĩ
    public void setName(String name) {
        this.name = name;
    }

    // trả về chuyên khoa của bác sĩ
    public String getSpecialization() {
        return specialization;
    }

    // cập nhật chuyên khoa của bác sĩ
    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    // trả về số lượng lịch trống
    public int getAvailability() {
        return availability;
    }

    // cập nhật số lượng lịch trống
    public void setAvailability(int availability) {
        this.availability = availability;
    }

    // trả về chuỗi biểu diễn thông tin của đối tượng bác sĩ
    @Override
    public String toString() {
        return "Doctor{" + code + ", " + name + ", " + specialization + ", " + availability + '}';
    }
}

