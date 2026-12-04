package view;

import controller.ManagerTask;
import model.Task;

public class Main {

    public static void main(String[] args) {
        ManagerTask control = new ManagerTask();
        TaskView view = new TaskView();

        while (true) {
            int choice = view.showMenuAndGetChoice();

            switch (choice) {
                case 1:
                    view.showSectionHeader("Add Task");
                    try {
                        Task task = view.inputTask();
                        int idTask = control.add(
                                task.getTaskTypeID(),
                                task.getRequirementName(),
                                task.getDate(),
                                task.getPlanFrom(),
                                task.getPlanTo(),
                                task.getAssign(),
                                task.getReviewer());
                        view.displayMessage("Add success task id: " + idTask);
                    } catch (Exception e) {
                        view.displayMessage(e.getMessage());
                    }
                    break;

                case 2:
                    view.showSectionHeader("Del Task");
                    try {
                        int id = view.inputTaskId();
                        Task task = control.deleteTaskByID(id);
                        view.displayDeletedTask(task);
                    } catch (Exception e) {
                        view.displayMessage(e.getMessage());
                    }
                    break;

                case 3:
                    view.showSectionHeader("Show Task");
                    String data = control.getDataTasks();
                    view.displayTasks(data);
                    break;

                case 4:
                    System.exit(0);
            }
        }
    }
}