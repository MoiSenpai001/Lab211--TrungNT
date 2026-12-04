package controller;

import entity.Matrix;
import view.MatrixView;

public class MatrixController {

    private final MatrixView view;

    public MatrixController(MatrixView view) {
        this.view = view;
    }

    public void run() {
        while (true) {
            int choice = view.showMenuAndGetChoice();
            if (choice == 4) {
                break;
            }
            handleCalculation(choice);
        }
    }

    private void handleCalculation(int choice) {
        String title = "";
        char operator = ' ';

        switch (choice) {
            case 1:
                title = "Addition";
                operator = '+';
                break;
            case 2:
                title = "Subtraction";
                operator = '-';
                break;
            case 3:
                title = "Multiplication";
                operator = '*';
                break;
        }

        view.showOperationTitle(title);
        try {
            Matrix matrix1 = new Matrix(view.inputMatrixData(1));
            Matrix matrix2 = new Matrix(view.inputMatrixData(2));
            Matrix result = null;

            switch (choice) {
                case 1:
                    result = matrix1.add(matrix2);
                    break;
                case 2:
                    result = matrix1.subtract(matrix2);
                    break;
                case 3:
                    result = matrix1.multiply(matrix2);
                    break;
            }

            view.displayResult(matrix1, matrix2, result, operator);
        } catch (Exception e) {
            view.displayMessage(e.getMessage());
        }
    }
}