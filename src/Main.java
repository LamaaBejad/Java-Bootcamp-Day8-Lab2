import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Main {

    static Random random = new Random();

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 1. Write a program to find all of the longest word in a given dictionary.
        String[] words = {"cat", "dog", "red", "is", "am"};
        int maxLength = words[0].length();
        for (int i = 1; i < words.length; i++) {
            if (words[i].length() > maxLength) {
                maxLength = words[i].length();
            }
        }
        String result = "";
        for (int i = 0; i < words.length; i++) {
            if (words[i].length() == maxLength) {
                if (!result.equals("")) {
                    result = result + ", ";
                }
                result = result + "\"" + words[i] + "\"";
            }
        }
        System.out.println(result);

        // 2. Write a program that displays the number of occurrences of an element in the array.
        int[] arr2 = {1, 1, 1, 3, 3, 5};
        int[] elements = {3, 1, 9};
        for (int e = 0; e < elements.length; e++) {
            int count = 0;
            for (int i = 0; i < arr2.length; i++) {
                if (arr2[i] == elements[e]) {
                    count++;
                }
            }
            if (count > 1) {
                System.out.println(elements[e] + " occurs " + count + " times");
            } else {
                System.out.println(elements[e] + " occurs " + count + " time");
            }
        }

        // 3. Write a program to find the k largest elements in a given array.
        // Elements in the array can be in any order.
        int[] arr3 = {1, 4, 17, 7, 25, 3, 100};
        int k = 3;
        System.out.println("Original Array:");
        System.out.println(Arrays.toString(arr3));
        int[] sorted = Arrays.copyOf(arr3, arr3.length);
        Arrays.sort(sorted);
        System.out.println(k + " largest elements of the said array are:");
        for (int i = sorted.length - 1; i >= sorted.length - k; i--) {
            System.out.print(sorted[i] + " ");
        }
        System.out.println();

        // 4. Create a method to reverse an array of integers.
        // Implement the method without creating a new array.
        int[] arr4 = {5, 4, 3, 2, 1};
        reverse(arr4);
        System.out.println("Reversed Array:");
        for (int i = 0; i < arr4.length; i++) {
            System.out.print(arr4[i] + " ");
        }
        System.out.println();

        // 5. Write a menu driven Java program with following option:
        // 1. Accept elements of an array
        // 2. Display elements of an array
        // 3. Search the element within array
        // 4. Sort the array
        // 5. To Stop
        // The size of the array should be entered by the user.
        System.out.print("Enter the size of the array: ");
        int size = input.nextInt();
        int[] arr5 = new int[size];
        int choice = 0;
        while (choice != 5) {
            System.out.println("1. Accept elements of an array");
            System.out.println("2. Display elements of an array");
            System.out.println("3. Search the element within array");
            System.out.println("4. Sort the array");
            System.out.println("5. To Stop");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {
                case 1:
                    for (int i = 0; i < arr5.length; i++) {
                        System.out.print("Enter element " + (i + 1) + ": ");
                        arr5[i] = input.nextInt();
                    }
                    break;
                case 2:
                    System.out.println("Array elements: " + Arrays.toString(arr5));
                    break;
                case 3:
                    System.out.print("Enter the element to search: ");
                    int x = input.nextInt();
                    int index = -1;
                    for (int i = 0; i < arr5.length; i++) {
                        if (arr5[i] == x) {
                            index = i;
                            break;
                        }
                    }
                    if (index != -1) {
                        System.out.println(x + " found at index " + index);
                    } else {
                        System.out.println(x + " not found");
                    }
                    break;
                case 4:
                    Arrays.sort(arr5);
                    System.out.println("Array sorted: " + Arrays.toString(arr5));
                    break;
                case 5:
                    System.out.println("Program stopped.");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        }

        // 6. Create a method that generates a random number within a given range.
        // Allow the user to specify the range and call the method to display random numbers.
        System.out.print("Enter the minimum value of the range: ");
        int min = input.nextInt();
        System.out.print("Enter the maximum value of the range: ");
        int max = input.nextInt();
        System.out.print("Enter the number of random numbers to generate: ");
        int howMany = input.nextInt();
        System.out.println("Random numbers within the specified range:");
        for (int i = 0; i < howMany; i++) {
            System.out.print(generateRandom(min, max));
            if (i < howMany - 1) {
                System.out.print(" - ");
            }
        }
        System.out.println();

        // 7. Write a program that checks the strength of a password. Create a method that evaluates a
        // password based on criteria like length, inclusion of special characters, and uppercase/lowercase letters.
        // - We have three methods: checkLength, checkSpecialCharacters, and checkUpperCaseLowerCase,
        //   each of which assigns a score based on specific criteria.
        // - The totalScore is calculated by adding the scores from these methods.
        // - Classify the password as strong (8 or more), moderately strong (5 or more), or weak based on the totalScore.
        // - The criteria for scoring:
        //   * Length: 0-5 characters (0 points), 6-7 characters (2 points), 8 or more characters (3 points).
        //   * Special characters: Absence (0 points), Presence (2 points).
        //   * Uppercase and lowercase letters: Absence of both (0 points), presence of both (3 points).
        input.nextLine();
        System.out.print("Enter a password: ");
        String password = input.nextLine();
        int totalScore = checkLength(password)
                + checkSpecialCharacters(password)
                + checkUpperCaseLowerCase(password);
        if (totalScore >= 8) {
            System.out.println("Password is strong.");
        } else if (totalScore >= 5) {
            System.out.println("Password is moderately strong.");
        } else {
            System.out.println("Password is weak.");
        }

        // 8. Create a method that generates the Fibonacci sequence up to a specified number of terms.
        System.out.print("Enter the number of Fibonacci terms to generate: ");
        int n = input.nextInt();
        System.out.println("Fibonacci sequence with " + n + " terms:");
        printFibonacci(n);
    }

    // Q4
    public static void reverse(int[] arr) {
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    // Q6
    public static int generateRandom(int min, int max) {
        return random.nextInt(max - min + 1) + min;
    }

    // Q7
    public static int checkLength(String password) {
        int length = password.length();
        if (length >= 8) {
            return 3;
        } else if (length >= 6) {
            return 2;
        } else {
            return 0;
        }
    }

    public static int checkSpecialCharacters(String password) {
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (!Character.isLetterOrDigit(c)) {
                return 2;
            }
        }
        return 0;
    }

    public static int checkUpperCaseLowerCase(String password) {
        boolean hasUpper = false;
        boolean hasLower = false;
        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (Character.isUpperCase(c)) hasUpper = true;
            if (Character.isLowerCase(c)) hasLower = true;
        }
        if (hasUpper && hasLower) {
            return 3;
        }
        return 0;
    }

    // Q8
    public static void printFibonacci(int n) {
        int first = 0;
        int second = 1;
        for (int i = 0; i < n; i++) {
            System.out.print(first + " ");
            int next = first + second;
            first = second;
            second = next;
        }
        System.out.println();
    }
}