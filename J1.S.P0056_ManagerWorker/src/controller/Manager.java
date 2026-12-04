package controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import model.SalaryHistory;
import model.SalaryHistory.SalaryStatus;
import model.Worker;
import view.WorkerView;

public class Manager {

    private final List<Worker> workers;
    private final List<SalaryHistory> histories;
    private final WorkerView view;

    public Manager(WorkerView view) {
        this.histories = new ArrayList<>();
        this.workers = new ArrayList<>();
        this.view = view;
    }

    private boolean isExist(String id) {
        return getWorker(id) != null;
    }

    private Worker getWorker(String id) {
        for (Worker worker : workers) {
            if (worker.getId().equalsIgnoreCase(id)) {
                return worker;
            }
        }
        return null;
    }

    public void addWorker() throws Exception {
        Worker worker = view.inputWorker();
        if (isExist(worker.getId())) {
            throw new Exception("Worker with ID " + worker.getId() + " already exists.");
        }
        if (!workers.add(worker)) {
            throw new Exception("Can not add worker!");
        }
        view.displayMessage("Add success: \n" + worker);
    }

    public boolean addSalaryHistory(SalaryHistory history) {
        return histories.add(history);
    }

    public void upSalary() throws Exception {
        String code = view.inputWorkerId();
        double amount = view.inputSalaryAmount();
        Worker worker = changeSalary(SalaryStatus.UP, code, amount);
        SalaryHistory history = new SalaryHistory(worker.getId(), worker.getSalary(), SalaryStatus.UP, new Date());
        if (!addSalaryHistory(history)) {
            throw new Exception("Can not up salary!");
        }
        view.displayMessage("Up success: \n" + history);
    }

    public void downSalary() throws Exception {
        String code = view.inputWorkerId();
        double amount = view.inputSalaryAmount();
        Worker worker = changeSalary(SalaryStatus.DOWN, code, amount);
        SalaryHistory history = new SalaryHistory(worker.getId(), worker.getSalary(), SalaryStatus.DOWN, new Date());
        if (!addSalaryHistory(history)) {
            throw new Exception("Can not down salary!");
        }
        view.displayMessage("Down success: \n" + history);
    }

    private Worker changeSalary(SalaryStatus status, String code, double amount) throws Exception {
        if (workers.isEmpty()) {
            throw new Exception("List is empty! Can not change salary");
        }
        if (!isExist(code)) {
            throw new Exception("Can not found code!");
        }
        if (amount <= 0) {
            throw new Exception("Amount of money must be > 0 ");
        }
        Worker worker = getWorker(code);
        switch (status) {
            case UP:
                worker.setSalary(worker.getSalary() + amount);
                break;
            case DOWN:
                if (worker.getSalary() - amount < 0) {
                    throw new Exception("Can not down " + amount);
                }
                worker.setSalary(worker.getSalary() - amount);
                break;
        }
        return worker;
    }

    public void showHistory() throws Exception {
        if (histories.isEmpty()) {
            throw new Exception("History Salary is empty!!");
        }
        Collections.sort(histories);
        view.displayHistory(histories, workers);
    }

    public void showWorker() throws Exception {
        if (workers.isEmpty()) {
            throw new Exception("List Worker is empty!!");
        }
        view.displayWorkers(workers);
    }
}