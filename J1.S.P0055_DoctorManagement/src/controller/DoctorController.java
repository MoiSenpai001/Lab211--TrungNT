/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import model.Doctor;
import java.util.Map;
import model.DoctorService;
import view.DoctorView;

/**
 *
 * @author win
 */
public class DoctorController {

    private DoctorService doctorService;
    private DoctorView view;

    public DoctorController() {
        doctorService = new DoctorService();
        view = new DoctorView();
    }

    public void run() {
        view.addItem("Add Doctor");
        view.addItem("Update Doctor");
        view.addItem("Delete Doctor");
        view.addItem("Search Doctor");
        view.addItem("Display All Doctors");
        view.addItem("Exit");
        int choice;
        do {
            view.showMenu();
            choice = view.getChoice();
            switch (choice) {
                case 1:
                    addDoctor();
                    break;
                case 2:
                    updateDoctor();
                    break;
                case 3:
                    deleteDoctor();
                    break;
                case 4:
                    searchDoctor();
                    break;
                case 5:
                    displayAllDoctors();
                    break;
                case 6:
                    System.out.println("Exiting program...");
                    break;
            }
        } while (choice != 6);
    }

    public void addDoctor() {
        String code = view.getCode();
        String name = view.getName();
        String specialization = view.getSpecialization();
        int availability = view.getAvailability();
        Doctor doctor = new Doctor(code, name, specialization, availability);

        try {
            doctorService.addDoctor(doctor);
            view.setMess("Doctor added successfully: " + doctor);
            view.displayMessages();
        } catch (Exception e) {
            view.setError(e.getMessage()); 
            view.displayErrorMessages();
        }
    }

    public void updateDoctor() {
        String code = view.getCode();
        if (!doctorService.getDoctorMap().containsKey(code)) {
            view.setError("Doctor code doesn’t exist.");
            view.displayErrorMessages();
            return;
        }

        view.setMess("Before update: " + doctorService.getDoctorMap().get(code));
        view.displayMessages();
        view.setMess("ENTER NEW INFO:");
        view.displayMessages();

        String name = view.getName();
        String specialization = view.getSpecialization();
        int availability = view.getAvailability();

        try {
            doctorService.updateDoctor(code, name, specialization, availability);
            view.setMess("Doctor updated successfully!");
            view.displayMessages();
        } catch (Exception e) {
            view.setError(e.getMessage());
            view.displayErrorMessages();
        }
    }

    public void deleteDoctor() {
        String code = view.getCode();
        try {
            doctorService.deleteDoctor(code);
            view.setMess("Doctor deleted successfully!");
            view.displayMessages();
        } catch (Exception e) {
            view.setError(e.getMessage());
            view.displayErrorMessages();
        }
    }

    public void searchDoctor() {
        String input = view.getKeySearch();
        Map<String, Doctor> result = doctorService.searchDoctor(input);

        if (result.isEmpty()) {
            view.setError("No matching doctors found.");
            view.displayErrorMessages();
        } else {
            renderDoctorTable(result);
        }
    }

    public void displayAllDoctors() {
        if (doctorService.isEmpty()) {
            view.setError("List is empty!");
            view.displayErrorMessages();
            return;
        }
        renderDoctorTable(doctorService.getDoctorMap());
    }

    private void renderDoctorTable(Map<String, Doctor> targetMap) {
        String strHeader = String.format("%-10s %-20s %-20s %-10s", "Code", "Name", "Specialization", "Availability");
        view.setHeader(strHeader);
        StringBuilder body = new StringBuilder();
        for (Doctor doctor : targetMap.values()) {
            body.append(String.format("%-10s %-20s %-20s %-10s\n", doctor.getCode(), doctor.getName(),
                    doctor.getSpecialization(), doctor.getAvailability()));
        }
        view.setBody(body.toString());
        view.displayDoctors();
    }
}
