package view;

import entity.Matrix;
import utils.Validator;

public class MatrixView {

    public int showMenuAndGetChoice() {
        return Validator.getInt("==========Calculator program============\n"
                + "1. Addition Matrix\n"
                + "2. Subtraction Matrix\n"
                + "3. Multiplication Matrix\n"
                + "4. Quit\n"
                + "Enter your choice: ",
                "Just be 1 -> 4",
                "Please enter integer number",
                1, 4);
    }

    public void showOperationTitle(String title) {
        System.out.println("---------" + title + "---------");
    }

    public int[][] inputMatrixData(int numberOfMatrix) {
        int rows = Validator.getInt(
                "Enter Row Matrix " + numberOfMatrix + ": ",
                "Just be >0 ",
                "Please enter integer number!",
                1, Integer.MAX_VALUE);
        int cols = Validator.getInt(
                "Enter Column Matrix " + numberOfMatrix + ": ",
                "Just be >0 ",
                "Please enter integer number!",
                1, Integer.MAX_VALUE);

        int[][] data = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                data[i][j] = Validator.getInt(
                        String.format("Matrix%d[%d][%d]: ", numberOfMatrix, i + 1, j + 1),
                        "Error range!",
                        "Value of matrix is digit",
                        Integer.MIN_VALUE, Integer.MAX_VALUE);
            }
        }
        return data;
    }

    public void displayResult(Matrix m1, Matrix m2, Matrix res, char op) {
        System.out.println("-------------Result-------------");
        System.out.print(m1.toString());
        System.out.println(op);
        System.out.print(m2.toString());
        System.out.println("=");
        System.out.println(res.toString());
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }
}