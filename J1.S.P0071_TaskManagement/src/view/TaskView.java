package view;

import model.Task;
import utils.Validator;

public class TaskView {

    public int showMenuAndGetChoice() {
        return Validator.getInt("========= Task program =========\n"
                + "1.\tAdd Task\n"
                + "2.\tDelete task\n"
                + "3.\tDisplay Task\n"
                + "4.\texit\n"
                + "Enter your choice: ",
                "Just 1-> 4", "Invalid!", 1, 4);
    }

    public void showSectionHeader(String title) {
        System.out.println("------------" + title + "------------");
    }

    public Task inputTask() {
        Task task = new Task();

        task.setRequirementName(Validator.getString("Requirement Name: ",
                "Invalid!", "[A-Za-z0-9\\s]+"));

        task.setTaskTypeID(Validator.getInt("1. Code\n"
                + "2. Test\n"
                + "3. Design\n"
                + "4. Review\n"
                + "Enter your choice: ",
                "Just be 1 -> 4", "Invalid!", 1, 4));

        task.setDate(Validator.getDate("Enter Date: ",
                "Invalid! Please enter format: dd-MM-yyyy", "dd-MM-yyyy"));

        // Nhập Plan From (x.0 hoặc x.5)
        while (true) {
            double from = Validator.getDouble("From: ",
                    "Just be 8 -> 17", "Invalid!", 8, 17);
            if (isValidHalfHour(from)) {
                task.setPlanFrom(from);
                break;
            }
            System.out.println("Must be x.0 or x.5");
        }

        // Nhập Plan To (x.0 hoặc x.5)
        while (true) {
            double minTo = task.getPlanFrom() + 0.5;
            double to = Validator.getDouble("To: ",
                    "Just be " + minTo + "-> 17.5", "Invalid!", minTo, 17.5);
            if (isValidHalfHour(to)) {
                task.setPlanTo(to);
                break;
            }
            System.out.println("Must be x.0 or x.5");
        }

        task.setAssign(Validator.getString("Assignee: ",
                "Invalid!", "[A-Za-z0-9\\s]+"));

        task.setReviewer(Validator.getString("Reviewer: ",
                "Invalid!", "[A-Za-z0-9\\s]+"));

        return task;
    }

    public int inputTaskId() {
        return Validator.getInt("Task ID: ", "Error range!", "Invalid!",
                Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    public void displayTasks(String data) {
        if (data == null) {
            System.out.println("List is empty");
        } else {
            System.out.println(data);
        }
    }

    public void displayDeletedTask(Task task) {
        System.out.println("Delete success:");
        System.out.println(task);
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }

    private boolean isValidHalfHour(double value) {
        return (value * 2) % 1 == 0;
    }
}