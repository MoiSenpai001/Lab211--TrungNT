package view;

import java.text.SimpleDateFormat;
import java.util.List;
import model.SalaryHistory;
import model.Worker;
import utils.Validator;

public class WorkerView {

    public int showMenuAndGetChoice() {
        return Validator.getInt("======== Worker Management =========\n"
                + "1.\tAdd Worker\n"
                + "2.\tUp salary\n"
                + "3.\tDown salary\n"
                + "4.\tDisplay Information salary\n"
                + "5.\tExit\n"
                + "Enter your choice: ",
                "Just 1 -> 5", "Invalid!", 1, 5);
    }

    public Worker inputWorker() {
        Worker worker = new Worker();
        worker.input();
        return worker;
    }

    public String inputWorkerId() {
        return Validator.getString("Enter id: ", "Invalid!", "[Ww]\\d+").toUpperCase();
    }

    public double inputSalaryAmount() {
        return Validator.getDouble("Enter Salary: ", "salary must be > 0", "Invalid!",
                Double.MIN_VALUE, Double.MAX_VALUE);
    }

    public void displayHistory(List<SalaryHistory> histories, List<Worker> workers) {
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
        StringBuilder str = new StringBuilder();
        str.append(String.format("%7s%10s%10s%10s%10s%15s\n", "Code", "Name", "Age", "Salary", "Status", "Date"));

        for (SalaryHistory history : histories) {
            Worker worker = findWorkerById(workers, history.getWorkerID());
            if (worker != null) {
                str.append(String.format("%7s%10s%10d%10.0f%10s%15s\n",
                        history.getWorkerID(),
                        worker.getName(),
                        worker.getAge(),
                        history.getSalaryUpdate(),
                        history.getStatus(),
                        dateFormat.format(history.getDate())));
            }
        }
        System.out.println(str);
    }

    public void displayWorkers(List<Worker> workers) {
        StringBuilder str = new StringBuilder();
        str.append(String.format("%7s%10s%10s%10s%15s\n", "Code", "Name", "Age", "Salary", "workLocation"));
        for (Worker w : workers) {
            str.append(w);
        }
        System.out.println(str);
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }

    private Worker findWorkerById(List<Worker> workers, String id) {
        for (Worker w : workers) {
            if (w.getId().equalsIgnoreCase(id)) {
                return w;
            }
        }
        return null;
    }
}