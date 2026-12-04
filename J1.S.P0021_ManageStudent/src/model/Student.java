package model;

import java.util.ArrayList;
import java.util.List;

public class Student implements Comparable<Student> {

    private String id;
    private String studentName;
    private List<Enrollment> enrollments;

    public Student(String id, String studentName) {
        this.id = id;
        this.studentName = studentName;
        this.enrollments = new ArrayList<>();
    }

    public Student() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public List<Enrollment> getEnrollments() {
        return enrollments;
    }

    public void setEnrollments(List<Enrollment> enrollments) {
        this.enrollments = enrollments;
    }

    public void addEnrollment(Enrollment e) {
        this.enrollments.add(e);
    }

    @Override
    public int compareTo(Student t) {
        String thisLastName = extractLastName(this.studentName);
        String otherLastName = extractLastName(t.studentName);
        return thisLastName.compareTo(otherLastName);
    }

    private String extractLastName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            return "";
        }
        String[] parts = fullName.trim().split("\\s+");
        return parts[parts.length - 1];
    }
}
