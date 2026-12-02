import java.util.*;


public class Main {
    static final Random random6a = new Random();

    //1-------------------------------
    public static ArrayList<String> findLongestWords(String[] arr1) {
        ArrayList<String> list1 = new ArrayList<>();
        int max1 = 0;
        for (String str1 : arr1) {
            if (str1.length() > max1) {
                max1 = str1.length();
            }
        }
        for (String str1 : arr1) {
            if (str1.length() == max1) {
                list1.add(str1);
            }
        }
        return list1;
    }

    //2-------------------------------
    public static int countOccurrences(int[] arr2a, int num2b) {
        int num2c = 0;
        for (int num2d : arr2a) {
            if (num2d == num2b) {
                num2c++;
            }
        }
        return num2c;
    }

    //3-------------------------------
    public static void printKLargest(ArrayList<Integer> arr3a, int num3a) {
        if (num3a < 1 || num3a > arr3a.size()) {
            System.out.println("k must be between 1 and " + arr3a.size());
            return;
        }
        ArrayList<Integer> arr3b = new ArrayList<>(arr3a); // copy so the original stays unchanged
        Collections.sort(arr3b, Collections.reverseOrder());
        System.out.println(num3a + " largest elements of the said array are:");
        for (int num3b = 0; num3b < num3a; num3b++) {
            System.out.print(arr3b.get(num3b) + " ");
        }
        System.out.println();
    }

    //4-------------------------------
    public static void reverseArray(int[] arr4a) {
        int num4a = 0;
        int num4b = arr4a.length - 1;
        while (num4a < num4b) {
            int num4c = arr4a[num4a];
            arr4a[num4a] = arr4a[num4b];
            arr4a[num4b] = num4c;
            num4a++;
            num4b--;
        }
    }

    //5-------------------------------
    //6-------------------------------
    public static int generateRandom(int min6a, int max6a) {
        return random6a.nextInt(max6a - min6a + 1) + min6a;
    }

    //7-------------------------------
    public static int checkLength(String str7a) {
        int num7a = str7a.length();
        if (num7a >= 8) {
            return 3;
        } else if (num7a >= 6) {
            return 2;
        }
        return 0;
    }

    public static int checkSpecialCharacters(String str7a) {
        for (int num7a = 0; num7a < str7a.length(); num7a++) {
            if (!Character.isLetterOrDigit(str7a.charAt(num7a))) {
                return 2;
            }
        }
        return 0;
    }

    public static int checkUpperCaseLowerCase(String str7a) {
        boolean bool7a = false;
        boolean bool7b = false;
        for (int num7a = 0; num7a < str7a.length(); num7a++) {
            char char7a = str7a.charAt(num7a);
            if (Character.isUpperCase(char7a)) {
                bool7a = true;
            } else if (Character.isLowerCase(char7a)) {
                bool7b = true;
            }
        }
        return (bool7a && bool7b) ? 3 : 0;
    }

    //8-------------------------------
    public static long[] generateFibonacci(int num8a) {
        long[] arr8a = new long[num8a];
        for (int num8b = 0; num8b < num8a; num8b++) {
            if (num8b == 0) {
                arr8a[num8b] = 0;
            } else if (num8b == 1) {
                arr8a[num8b] = 1;
            } else {
                arr8a[num8b] = arr8a[num8b - 1] + arr8a[num8b - 2];
            }
        }
        return arr8a;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("1/ -----------------------------");
    /*
    1.Write a program to find all of the longest word in a given dictionary.
   */
        //  int []arr1 = {50,-20,0,30,40,60,10};

        System.out.println("Please enter the number of words");
        int n = input.nextInt();

        String[] arr1 = new String[n];

        for (int i = 0; i < n; i++) { //*
            System.out.println("enter word");
            arr1[i] = input.next();
        }

        if (arr1.length >= 1) {
            ArrayList<String> list1 = findLongestWords(arr1);
            for (int i = 0; i < list1.size(); i++) {
                System.out.print("\"" + list1.get(i) + "\"");
                if (i < list1.size() - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println();
        } else {
            System.out.println("Dictionary must have at least one word");
        }
        System.out.println("2/ -----------------------------");
    /*
    2. Write a program that displays the number of occurrences of an element in the array.
        Original Array:
       [1,1,1,3,3,5]
   */
        int[] arr2a = {1, 1, 1, 3, 3, 5};
        int[] arr2b = {3, 1, 9};

        for (int num2a : arr2b) {
            int num2c = countOccurrences(arr2a, num2a);
            System.out.println(num2a + " occurs " + num2c + (num2c > 1 ? " times" : " time"));
        }


        System.out.println("3/ -----------------------------");
    /*
    3.Write a program to find the k largest elements in a given array.
    Elements in the array can be in any order.
    Original Array:
    [1, 4, 17, 7, 25, 3, 100]

   */
        ArrayList<Integer> arr3a = new ArrayList<>();

        arr3a.add(1);
        arr3a.add(4);
        arr3a.add(17);
        arr3a.add(7);
        arr3a.add(25);
        arr3a.add(3);
        arr3a.add(100);

        System.out.println("Enter k :");
        int num3a = input.nextInt();
        printKLargest(arr3a, num3a);

        System.out.println("4/ -----------------------------");
    /*
    4. Create a method to reverse an array of integers. Implement the method without creating a new
    array.
        Original Array:

    [5,4,3,2,1] Expected Output:
   */
        int[] arr4a = {5, 4, 3, 2, 1};
        reverseArray(arr4a);
        System.out.println("Reversed Array:");
        for (int num4a : arr4a) {
            System.out.print(num4a);
        }
        System.out.println();

        System.out.println("5/ -----------------------------");
    /*
    5. Write a menu driven Java program with following option:

        1. Accept elements of an array

        2. Display elements of an array

        3. Search the element within array

        4. Sort the array

        5. To Stop

        the size of the array should be entered by the user.
   */
        System.out.println("Enter the size of the array :");
        int num5a = input.nextInt();
        int[] arr5a = new int[num5a];
        boolean bool5a = false;
        int num5b;

        do {
            System.out.println("\n1. Accept elements of an array");
            System.out.println("2. Display elements of an array");
            System.out.println("3. Search the element within array");
            System.out.println("4. Sort the array");
            System.out.println("5. To Stop");
            System.out.print("Your choice: ");
            num5b = input.nextInt();

            switch (num5b) {
                case 1:
                    for (int num5c = 0; num5c < arr5a.length; num5c++) {
                        System.out.print("Enter element " + (num5c + 1) + " : ");
                        arr5a[num5c] = input.nextInt();
                    }
                    bool5a = true;
                    break;
                case 2:
                    if (!bool5a) {
                        System.out.println("Please accept elements first (option 1).");
                    } else {
                        System.out.println(Arrays.toString(arr5a));
                    }
                    break;
                case 3:
                    if (!bool5a) {
                        System.out.println("Please accept elements first (option 1).");
                    } else {
                        System.out.print("Enter the element to search for : ");
                        int num5d = input.nextInt();
                        int num5e = -1;
                        for (int num5f = 0; num5f < arr5a.length; num5f++) {
                            if (arr5a[num5f] == num5d) {
                                num5e = num5f;
                                break;
                            }
                        }
                        if (num5e == -1) {
                            System.out.println(num5d + " was not found.");
                        } else {
                            System.out.println(num5d + " was found at index " + num5e);
                        }
                    }
                    break;
                case 4:
                    if (!bool5a) {
                        System.out.println("Please accept elements first (option 1).");
                    } else {
                        Arrays.sort(arr5a);
                        System.out.println("Sorted: " + Arrays.toString(arr5a));
                    }
                    break;
                case 5:
                    System.out.println("Stopped.");
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        } while (num5b != 5);


        System.out.println("6/ -----------------------------");
    /*
    6. Create a method that generates a random number within a given range. Allow the user to
        specify the range and call the method to display random numbers.

        Hint: use Random class
   */
        System.out.println("Enter the minimum value of the range: ");
        int num6a = input.nextInt();

        System.out.println("Enter the maximum value of the range: ");
        int num6b = input.nextInt();

        System.out.println("Enter the number of random numbers to generate: ");
        int num6c = input.nextInt();

        if (num6a > num6b) {
            System.out.println("Minimum must be less than or equal to maximum.");
        } else {
            System.out.println("Random numbers within the specified range:");
            for (int num6d = 0; num6d < num6c; num6d++) {
                System.out.print(generateRandom(num6a, num6b) + " ");
            }
            System.out.println();
        }

        System.out.println("7/ -----------------------------");

    /*
    7. Write a program that checks the strength of a password. Create a method that evaluates a
       password based on criteria like length, inclusion of special characters, and
       uppercase/lowercase letters.

        - We have three methods: checkLength, checkSpecialCharacters, and
        checkUpperCaseLowerCase, each of which assigns a score based on specific criteria.
        - The totalScore is calculated by adding the scores from these methods.
        - Classify the password as strong (8 or more), moderately strong (5 or more), or weak
        based on the totalScore. -The criteria for scoring:
        . Length: 0-5 characters (0 points), 6-7 characters (2 points), 8 or more characters
        (3 points).
        . Special characters: Absence (0 points), Presence (2 points).
        . Uppercase and lowercase letters: Absence of both (0 points), presence of both (3
        points).

   */
        input.nextLine();
        System.out.println("Enter a password: ");
        String str7a = input.nextLine();

        int num7a = checkLength(str7a);
        int num7b = checkSpecialCharacters(str7a);
        int num7c = checkUpperCaseLowerCase(str7a);
        int num7d = num7a + num7b + num7c;

        if (num7d >= 8) {
            System.out.println("Password is strong.");
        } else if (num7d >= 5) {
            System.out.println("Password is moderately strong.");
        } else {
            System.out.println("Password is weak.");
        }
        System.out.println("8/ -----------------------------");
    /*
    8. Create a method that generates the Fibonacci sequence up to a specified number of terms.
        Hint: The Fibonacci sequence is a mathematical sequence of numbers that starts with 0 and 1,
        and each subsequent number in the sequence is the sum of the two preceding ones.

   */
        System.out.println("Enter the number of Fibonacci terms to generate: ");
        int num8a = input.nextInt();

        if (num8a < 1) {
            System.out.println("Number of terms must be at least 1.");
        } else {
            long[] arr8a = generateFibonacci(num8a);
            System.out.println("Fibonacci sequence with " + num8a + " terms:");
            for (long num8c : arr8a) {
                System.out.print(num8c + " ");
            }
            System.out.println();
        }

        input.close();

    }
}