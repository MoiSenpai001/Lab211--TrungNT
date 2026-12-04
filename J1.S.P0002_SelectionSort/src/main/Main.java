package main;

import java.util.Random; // for generating random numbers
import java.util.Scanner; // for reading user input from console

// Main class to generate, display, and sort an array using Selection Sort
public class Main {

    // entry point of the application
    public static void main(String[] args) {
        // get valid array size (positive integer) from user
        int size = getInt("Enter number of array:",
                "Error range(number>0)", "Invalid!", 1, Integer.MAX_VALUE);

        int[] array = generateRandomArray(size); // generate random integer array

        // display array before sorting
        System.out.print("Unsorted array:");
        display(array);

        // sort the array in ascending order using selection sort
        selectionSort(array);

        // display array after sorting
        System.out.print("Sorted array:");
        display(array);
    }

    // generates an array of random integers within the range of the array length
    public static int[] generateRandomArray(int size) {
        int[] array = new int[size]; // allocate array with specified size
        Random randomObj = new Random(); // random number generator

        // fill each element with a random integer from 0 to size - 1
        for (int i = 0; i < array.length; i++) {
            array[i] = randomObj.nextInt(array.length);
        }

        return array; // return populated array
    }

    // displays all array elements in bracketed format
    public static void display(int[] array) {
        String string = " ["; // opening bracket for formatted output

        // append each element with comma separators
        for (int i = 0; i < array.length; i++) {
            string += array[i];

            if (i < array.length - 1) {
                string += ", "; // comma separator between elements
            } else {
                string += "]"; // closing bracket after the last element
            }
        }

        System.out.println(string); // print formatted array string
    }

    // sorts the array in ascending order using the Selection Sort algorithm
    public static void selectionSort(int[] array) {
        int temp; // temporary variable for swapping elements
        int minIndex; // index of the smallest element in the unsorted portion

        // move the boundary of the unsorted portion one element at a time
        for (int i = 0; i < array.length - 1; i++) {
            minIndex = i; // assume current boundary element is the minimum

            // find the index of the smallest remaining element
            for (int j = i + 1; j < array.length; j++) {
                if (array[minIndex] > array[j]) {
                    minIndex = j; // update minimum index
                }
            }

            // swap the found minimum element with the current boundary element
            if (minIndex != i) {
                temp = array[minIndex];
                array[minIndex] = array[i];
                array[i] = temp;
            }
        }
    }

    // prompts the user until a valid integer within [min, max] is entered
    public static int getInt(
            String messageInfo,
            String messageErrorOutOfRange,
            String messageErrorInvalidNumber,
            int min, int max) {
        Scanner scanner = new Scanner(System.in); // scanner for reading console input

        // loop until valid input is received
        do {
            try {
                System.out.println(messageInfo); // display input prompt
                int number = Integer.parseInt(scanner.nextLine()); // parse user input

                // check if number is within the allowed range
                if (number >= min && number <= max) {
                    return number; // return valid integer
                }
                System.out.println(messageErrorOutOfRange); // out-of-range error message
            } catch (NumberFormatException e) {
                System.out.println(messageErrorInvalidNumber); // invalid number format error message
            }
        } while (true);
    }
}