package ui;

import java.util.Arrays; // for formatting arrays as strings
import java.util.Random; // for generating random numbers
import java.util.Scanner; // for reading user input from console

// Main class for linear searching in a random integer array
public class Main {

    // entry point of the application
    public static void main(String[] args) {
        // get array size and search value from user
        int number = getInt("Enter number of array: ", "Please enter number > 0",
                "Please enter integer number", 1, Integer.MAX_VALUE);
        int key = getInt("Enter search value: ", "Error range!",
                "Please enter integer number", Integer.MIN_VALUE, Integer.MAX_VALUE);

        int[] randomArray = generateRandomArray(number); // generate random integer array
        System.out.println("The array: ");
        display(randomArray);

        // find and display the first occurrence of key
        int firstIndex = linearSearch(randomArray, key);
        if (firstIndex == -1) {
            System.out.println("Can not found key!");
        } else {
            System.out.println("Found " + key + " at index: " + firstIndex);
        }
    }

    // searches and returns the first index of key, or -1 if not found
    public static int linearSearch(int[] array, int key) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == key) {
                return i; // return immediately upon first match
            }
        }
        return -1; // key not found
    }


    // generates an array of random integers with the specified size
    public static int[] generateRandomArray(int number) {
        int[] array = new int[number]; // allocate array of requested size
        Random random = new Random(); // random number generator

        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(array.length);
        }

        return array;
    }

    // displays all elements of the array in bracketed format
    public static void display(int array[]) {
        String str = "["; // opening bracket for array output

        for (int i = 0; i < array.length; i++) {
            str += array[i];
            if (i == array.length - 1) {
                str += "]"; // closing bracket after last element
            } else {
                str += ", "; // comma separator between elements
            }
        }

        System.out.println(str);
    }

    // prompts the user until a valid integer within [min, max] is entered
    public static int getInt(String messageInfo, String messsageErrorOutOfRange,
            String messageErrorNumber, int min, int max) {
        Scanner sc = new Scanner(System.in); // scanner for reading console input

        do {
            try {
                System.out.print(messageInfo);
                int number = Integer.parseInt(sc.nextLine());
                if (number >= min && number <= max) {
                    return number;
                } else {
                    System.out.println(messsageErrorOutOfRange);
                }
            } catch (NumberFormatException e) {
                System.out.println(messageErrorNumber);
            }
        } while (true);
    }
}