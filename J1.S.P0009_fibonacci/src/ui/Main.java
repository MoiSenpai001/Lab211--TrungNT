package ui;

import java.util.Scanner; // for reading user input from console

// Main class for displaying a user-specified number of Fibonacci elements
public class Main {

    // entry point of the application
    public static void main(String[] args) {
        // get valid sequence length from user
        int count = getInt("Enter number of Fibonacci sequence: ",
                "Please enter number > 0", "Please enter integer number",
                1, Integer.MAX_VALUE);

        System.out.println("The " + count + " sequence fibonacci: "); // print sequence header

        // loop to generate and display the first count Fibonacci numbers
        for (int i = 0; i < count; i++) {
            System.out.print(generateFibonacci(i)); // print current Fibonacci number

            // print separator between numbers or period at the end
            if (i < count - 1) {
                System.out.print(", "); // comma separator for intermediate numbers
            } else {
                System.out.println("."); // period and newline after the last number
            }
        }
    }

    // recursively calculates the Fibonacci number at the given index
    public static int generateFibonacci(int number) {
        switch (number) {
            case 0:
                return 0; // base case for F(0)
            case 1:
                return 1; // base case for F(1)
            default:
                // recursive step: F(n) = F(n - 1) + F(n - 2)
                return generateFibonacci(number - 1) + generateFibonacci(number - 2);
        }
    }

    // prompts the user until a valid integer within [min, max] is entered
    public static int getInt(String messageInfo, String messageErrorOutOfRange,
            String messageErrorNumber, int min, int max) {
        Scanner sc = new Scanner(System.in); // scanner for reading console input

        // loop until valid input is received
        do {
            try {
                System.out.print(messageInfo); // display input prompt
                int number = Integer.parseInt(sc.nextLine()); // parse user input

                // check if number is within the allowed range
                if (number >= min && number <= max) {
                    return number; // return valid integer
                } else {
                    System.out.println(messageErrorOutOfRange); // out-of-range error message
                }
            } catch (NumberFormatException e) {
                System.out.println(messageErrorNumber); // invalid number format error message
            }
        } while (true);
    }
}