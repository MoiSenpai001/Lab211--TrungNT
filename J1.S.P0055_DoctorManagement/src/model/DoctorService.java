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
