package ui;

import java.util.Random; // for generating random numbers
import java.util.Scanner; // for reading user input from console

// Main class for generating, sorting, and searching an integer array
public class Main {

    // entry point of the application
    public static void main(String[] args) {
        // get valid array size from user
        int number = getInt("Enter number of array: ", "Please enter number > 0",
                "Please enter integer number", 1, Integer.MAX_VALUE);

        int[] randomArray = null; // stores generated integer array
        randomArray = generateRandomArray(number); // populate array with random numbers

        // sort array and display the sorted result
        bubbleSort(randomArray);
        System.out.println("Sorted array: ");
        display(randomArray);

        // get target search value from user
        int key = getInt("Enter search value: ", "Error range!",
                "Please enter integer number", Integer.MIN_VALUE, Integer.MAX_VALUE);

        // search for the target value using binary search
        int index = binarySearch(randomArray, key); // index of found element or -1

        // display search result
        if (index == -1) {
            System.out.println("Can not found key!"); // target value not in array
        } else {
            System.out.println("Found " + key + " at index: " + index); // print found index
        }
    }

    // performs binary search on a sorted array to find the target key
    public static int binarySearch(int array[], int key) {
        int left = 0; // starting index of search range
        int right = array.length - 1; // ending index of search range

        // narrow search range until key is found or range is exhausted
        while (left <= right) {
            int mid = (left + right) / 2; // middle index of current range

            if (array[mid] == key) {
                return mid; // key found at middle index
            } else if (array[mid] < key) {
                left = mid + 1; // search right half
            } else {
                right = mid - 1; // search left half
            }
        }

        return -1; // key not found
    }

    // generates an array of random integers with the specified size
    public static int[] generateRandomArray(int number) {
        int[] array = new int[number]; // allocate array of requested size
        Random random = new Random(); // random number generator

        // fill each element with a random integer from 0 to number - 1
        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(array.length);
        }

        return array; // return populated array
    }

    // displays all elements of the array in bracketed format
    public static void display(int array[]) {
        String str = "["; // opening bracket for array output

        // append each element with comma separators
        for (int i = 0; i < array.length; i++) {
            str += array[i];
            if (i == array.length - 1) {
                str += "]"; // closing bracket after last element
            } else {
                str += ", "; // comma separator between elements
            }
        }

        System.out.println(str); // print formatted array string
    }

    // sorts the array in ascending order
    public static void bubbleSort(int array[]) {
        int temp; // temporary variable for swapping elements

        // compare pairs of elements and swap if out of order
        for (int i = 0; i < array.length - 1; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if (array[i] > array[j]) {
                    temp = array[i];
                    array[i] = array[j];
                    array[j] = temp;
                }
            }
        }
    }

    // prompts the user until a valid integer within [min, max] is entered
    public static int getInt(String messageInfo, String messsageErrorOutOfRange,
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
                    System.out.println(messsageErrorOutOfRange); // out-of-range error message
                }
            } catch (NumberFormatException e) {
                System.out.println(messageErrorNumber); // invalid number format error message
            }
        } while (true);
    }
}