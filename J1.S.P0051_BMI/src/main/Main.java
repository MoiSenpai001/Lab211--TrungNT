/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main;

/**
 *
 * @author win
 */
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("========= Calculator Program =========");
            System.out.println("1. Normal Calculator");
            System.out.println("2. BMI Calculator");
            System.out.println("3. Exit");

            int choice = getInt(sc, "Please choice one option: ", 1, 3);

            switch (choice) {
                case 1:
                    handleNormal(sc);
                    break;
                case 2:
                    handleBMI(sc);
                    break;
                case 3:
                    System.exit(0);
                    break;
            }
        }
    }

    private static int getInt(Scanner sc, String msg, int min, int max) {
        while (true) {
            try {
                System.out.print(msg);
                int n = Integer.parseInt(sc.nextLine());
                if (n >= min && n <= max) {
                    return n;
                }
                System.out.println("Just be " + min + "->" + max);
            } catch (NumberFormatException e) {
                System.out.println("Invalid!");
            }
        }
    }

    private static double getDouble(Scanner sc, String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Double.parseDouble(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid!");
            }
        }
    }

    private static void handleNormal(Scanner sc) {
        System.out.println("----- Normal Calculator -----");
        double a = getDouble(sc, "Enter number: ");

        while (true) {
            System.out.print("Enter Operator: ");
            String op = sc.nextLine().trim();

            if (op.equals("=")) {
                System.out.println("Result: " + a);
                break;
            }

            if (!op.matches("^[\\+\\-\\*/\\^]$")) {
                System.out.println("Please input (+, -, *, /, ^)");
                continue;
            }

            double b = getDouble(sc, "Enter number: ");

            try {
                switch (op) {
                    case "+":
                        a += b;
                        break;
                    case "-":
                        a -= b;
                        break;
                    case "*":
                        a *= b;
                        break;
                    case "/":
                        if (b == 0) {
                            throw new ArithmeticException("Can not divide with 0!");
                        }
                        a /= b;
                        break;
                    case "^":
                        a = Math.pow(a, b);
                        break;
                }
                System.out.println("Memory: " + a);
            } catch (ArithmeticException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static void handleBMI(Scanner sc) {
        System.out.println("----- BMI Calculator -----");
        double weight = getDouble(sc, "Enter Weight(kg): ");
        double height = getDouble(sc, "Enter Height(cm): ");

        double bmi = weight / Math.pow(height / 100, 2);
        String status;

        if (bmi < 19) {
            status = "UNDER STANDARD";
        } else if (bmi <= 25) {
            status = "STANDARD";
        } else if (bmi <= 30) {
            status = "OVER WEIGHT";
        } else if (bmi <= 40) {
            status = "FAT";
        } else {
            status = "VERY FAT";
        }

        System.out.printf("BMI Number: %.2f\n", bmi);
        System.out.println("BMI Status: " + status);
    }
}
