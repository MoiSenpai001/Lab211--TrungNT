package main;

import controller.Manager;
import view.WorkerView;

public class Main {

    public static void main(String[] args) {
        WorkerView view = new WorkerView();
        Manager control = new Manager(view);

        do {
            int choice = view.showMenuAndGetChoice();
            try {
                switch (choice) {
                    case 1:
                        control.addWorker();
                        break;
                    case 2:
                        control.upSalary();
                        break;
                    case 3:
                        control.downSalary();
                        break;
                    case 4:
                        control.showHistory();
                        break;
                    case 5:
                        System.exit(0);
                }
            } catch (Exception ex) {
                view.displayMessage(ex.getMessage());
            }
        } while (true);
    }
}