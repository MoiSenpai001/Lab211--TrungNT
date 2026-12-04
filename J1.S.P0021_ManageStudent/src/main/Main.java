package main;

import controller.Controller;
import view.StudentView;

public class Main {

    public static void main(String[] args) {
        StudentView view = new StudentView();
        Controller controller = new Controller(view);

        try {
            controller.generateStudent();
        } catch (Exception ex) {
            view.displayMessage(ex.getMessage());
        }

        while (true) {
            int choice = view.showMenuAndGetChoice();
            try {
                switch (choice) {
                    case 1:
                        controller.addStudent();
                        break;
                    case 2:
                        controller.findAndSort();
                        break;
                    case 3:
                        controller.updateOrDelete();
                        break;
                    case 4:
                        controller.report();
                        break;
                    case 5:
                        return;
                }
            } catch (Exception ex) {
                view.displayMessage(ex.getMessage());
            }
        }
    }
}