package view;

import java.util.List;
import java.util.Map;
import java.util.Scanner;
import model.Course;
import model.Enrollment;
import model.Student;
import utils.Validator;

public class StudentView {

    private final Scanner scanner = new Scanner(System.in);

    public int showMenuAndGetChoice() {
        System.out.println("\tWELCOME TO STUDENT MANAGEMENT");
        System.out.println(" 1. Create");
        System.out.println(" 2. Find and Sort");
        System.out.println(" 3. Update/Delete");
        System.out.println(" 4. Report");
        System.out.println(" 5. Exit");
        return Validator.getInt("Enter choice: ", "Enter 1->5", "Invalid!", 1, 5);
    }

    public String inputId() {
        return Validator.getString("Enter id: ", "Invalid!", "[Ss]\\d+");
    }

    public String inputName() {
        return Validator.getString("Enter name student: ", "Invalid!", "[A-Za-z\\s]+").toUpperCase();
    }

    public String inputSearchName() {
        System.out.print("Enter name student: ");
        return scanner.nextLine();
    }

    public String inputSemester(String prompt) {
        return Validator.getString(prompt, "Invalid!", "^(Spring|Summer|Fall)\\d{4}$");
    }

    public Course inputCourse() {
        int choice = Validator.getInt(
                "Only three courses:\n"
                + "\t1-Java\n"
                + "\t2-.Net\n"
                + "\t3-C/C++\n"
                + "Enter your choice: ",
                "Please enter number 1->3", "Invalid", 1, 3);
        return Course.getLanguage(choice);
    }

    public boolean inputContinue() {
        String choice = Validator.getString("Do you want to continue (Y/N)? ",
                "Just (Y or N) ", "^[YNyn]$");
        return choice.equalsIgnoreCase("Y");
    }

    public String inputUpdateOrDelete() {
        return Validator.getString("Do you want to update (U) or delete (D): ",
                "Just (U or D)", "^[UuDd]$");
    }

    public int inputRecordChoice(String action, int max) {
        return Validator.getInt("Enter choice record you want to " + action + ": ",
                "Enter 1->" + max, "Invalid!", 1, max);
    }

    public void displayEnrollments(Student student) {
        System.out.println("Enrollments of " + student.getStudentName() + ":");
        List<Enrollment> enrollments = student.getEnrollments();
        for (int i = 0; i < enrollments.size(); i++) {
            Enrollment e = enrollments.get(i);
            System.out.printf("%d. Semester: %s | Course: %s\n",
                    i + 1, e.getSemester(), e.getCourse().valueLanguage());
        }
    }

    public void displayStudentList(List<Student> students) {
        if (students.isEmpty()) {
            System.out.println("List is empty.");
            return;
        }
        StringBuilder str = new StringBuilder();
        str.append(String.format("|%5s|%20s|%10s|%15s|\n", "No.", "Student Name", "Semester", "Course Name"));
        int count = 1;
        for (Student student : students) {
            for (Enrollment e : student.getEnrollments()) {
                str.append(String.format("|%5d|%20s|%10s|%15s|\n",
                        count++,
                        student.getStudentName(),
                        e.getSemester(),
                        e.getCourse().valueLanguage()));
            }
        }
        System.out.println(str);
    }

    public void displayReport(Map<String, Integer> reports) {
        StringBuilder str = new StringBuilder();
        str.append(String.format("|%5s|%20s|%10s|%15s|\n", "No.", "Student Name", "Course", "Total of Course"));
        int count = 1;
        for (Map.Entry<String, Integer> entry : reports.entrySet()) {
            String[] parts = entry.getKey().split("#");
            String studentName = parts[1];
            String course = parts[2];
            int total = entry.getValue();
            str.append(String.format("|%5d|%20s|%10s|%15d|\n", count++, studentName, course, total));
        }
        System.out.println(str);
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}