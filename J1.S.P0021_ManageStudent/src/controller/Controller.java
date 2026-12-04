package controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import model.Course;
import model.Enrollment;
import model.Student;
import view.StudentView;

public class Controller {

    private final ArrayList<Student> students;
    private final StudentView view;

    public Controller(StudentView view) {
        this.students = new ArrayList<>();
        this.view = view;
    }

    // ==================== BUSINESS LOGIC (từ BO cũ) ====================

    public boolean isEmpty() {
        return students.isEmpty();
    }

    public Student getStudentById(String id) {
        for (Student s : students) {
            if (s.getId().equalsIgnoreCase(id)) {
                return s;
            }
        }
        return null;
    }

    public boolean isExisted(String id, String semester, Course course) {
        Student s = getStudentById(id);
        if (s != null) {
            for (Enrollment e : s.getEnrollments()) {
                if (e.getSemester().equalsIgnoreCase(semester) && e.getCourse() == course) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean create(String id, String name, String semester, Course course) throws Exception {
        Student existingStudent = getStudentById(id);

        if (existingStudent != null) {
            if (!existingStudent.getStudentName().equalsIgnoreCase(name)) {
                throw new Exception("This ID already exists but with a different name!");
            }
            if (isExisted(id, semester, course)) {
                throw new Exception("This enrollment is existed for this student!");
            }
            existingStudent.addEnrollment(new Enrollment(semester, course));
            return true;
        } else {
            Student newStudent = new Student(id, name);
            newStudent.addEnrollment(new Enrollment(semester, course));
            return students.add(newStudent);
        }
    }

    public int getTotalEnrollments() {
        int total = 0;
        for (Student s : students) {
            total += s.getEnrollments().size();
        }
        return total;
    }

    public List<Student> getListStudentByName(String name) {
        List<Student> result = new ArrayList<>();
        for (Student s : students) {
            if (s.getStudentName().toLowerCase().contains(name.toLowerCase())) {
                result.add(s);
            }
        }
        return result;
    }

    private Map<String, Integer> generateReportData() {
        Map<String, Integer> reports = new LinkedHashMap<>();
        for (Student student : students) {
            for (Enrollment e : student.getEnrollments()) {
                String key = student.getId() + "#" + student.getStudentName() + "#" + e.getCourse().valueLanguage();
                reports.put(key, reports.getOrDefault(key, 0) + 1);
            }
        }
        return reports;
    }

    // ==================== CONTROLLER FLOW ====================

    public void addStudent() {
        while (true) {
            String id = view.inputId();
            Student existingStudent = getStudentById(id);
            String name;

            if (existingStudent == null) {
                name = view.inputName();
            } else {
                name = existingStudent.getStudentName();
                view.displayMessage("Name Student auto-filled: " + name);
            }

            String semester = view.inputSemester("Enter Semester: ");
            Course course = view.inputCourse();

            try {
                if (create(id, name, semester, course)) {
                    view.displayMessage("Add success!");
                }
            } catch (Exception e) {
                view.displayMessage("Add Fail: " + e.getMessage());
            }

            if (getTotalEnrollments() >= 10) {
                if (!view.inputContinue()) {
                    return;
                }
            }
        }
    }

    public void findAndSort() throws Exception {
        String name = view.inputSearchName();
        List<Student> result = getListStudentByName(name);
        if (result.isEmpty()) {
            throw new Exception("Cannot found!!!");
        }
        Collections.sort(result);
        view.displayStudentList(result);
    }

    public void updateOrDelete() throws Exception {
        String id = view.inputId();
        Student student = getStudentById(id);
        if (student == null || student.getEnrollments().isEmpty()) {
            throw new Exception("Cannot find student or no enrollments!!!");
        }

        String choose = view.inputUpdateOrDelete();
        if (choose.equalsIgnoreCase("u")) {
            update(student);
        } else {
            delete(student);
        }
    }

    private void update(Student student) throws Exception {
        view.displayEnrollments(student);
        int choice = view.inputRecordChoice("update", student.getEnrollments().size());
        Enrollment enrollmentToUpdate = student.getEnrollments().get(choice - 1);

        String newSemester = view.inputSemester("Enter new Semester: ");
        Course newCourse = view.inputCourse();

        if (!enrollmentToUpdate.getSemester().equalsIgnoreCase(newSemester)
                || enrollmentToUpdate.getCourse() != newCourse) {
            if (isExisted(student.getId(), newSemester, newCourse)) {
                throw new Exception("New record is duplicated!!");
            }
            enrollmentToUpdate.setSemester(newSemester);
            enrollmentToUpdate.setCourse(newCourse);
            view.displayMessage("Update success!");
        } else {
            view.displayMessage("Nothing changed.");
        }
    }

    private void delete(Student student) {
        view.displayEnrollments(student);
        int choice = view.inputRecordChoice("delete", student.getEnrollments().size());

        Enrollment removed = student.getEnrollments().remove(choice - 1);
        view.displayMessage("Deleted: " + removed.getSemester() + " - " + removed.getCourse().valueLanguage());

        if (student.getEnrollments().isEmpty()) {
            students.remove(student);
        }
    }

    public void report() throws Exception {
        if (students.isEmpty()) {
            throw new Exception("List is empty!!!");
        }
        Map<String, Integer> reports = generateReportData();
        view.displayReport(reports);
    }

    public void generateStudent() throws Exception {
        create("S1", "Tran Quoc Tuan", "Fall2022", Course.JAVA);
        create("S1", "Tran Quoc Tuan", "Summer2022", Course.DOT_NET);
        create("S1", "Tran Quoc Tuan", "Fall2022", Course.C_CPP);
        create("S2", "Doan Duy Huy", "Fall2021", Course.JAVA);
        create("S2", "Doan Duy Huy", "Spring2022", Course.JAVA);
        create("S3", "Le Thi Hoa", "Fall2022", Course.DOT_NET);
        create("S4", "Le Thi Quynh", "Fall2022", Course.JAVA);
        create("S5", "Le Trong Nhat", "Fall2022", Course.DOT_NET);
        create("S5", "Le Trong Nhat", "Summer2022", Course.JAVA);
        create("S6", "Le Van Quyen", "Fall2022", Course.JAVA);
    }
}