
import java.util.Scanner;

public class MiddleDigitFinder {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = scanner.nextInt();

        int middleDigit = findMiddleDigit(number);
        System.out.println("The middle digit is: " + middleDigit);

        scanner.close();
    }

    /**
     * Finds the middle digit of an integer.
     * If the number has an even number of digits, it returns the second of the two middle digits.
     *
     * @param n The integer to find the middle digit of.
     * @return The middle digit.
     */
    public static int findMiddleDigit(int n) {
        // Handle negative numbers by taking the absolute value
        n = Math.abs(n); 

        // Convert the number to a string to easily get its length
        String s = String.valueOf(n);
        int length = s.length();

        if (length == 0) {
            // Handle the case of 0 or empty string (though 0 would be handled by abs(0))
            return 0; 
        }

        int middleIndex;
        if (length % 2 == 1) {
            // Odd number of digits, there's a single middle digit
            middleIndex = length / 2;
        } else {
            // Even number of digits, we take the second of the two middle digits
            middleIndex = length / 2; 
        }

        // Extract the character at the middle index and convert it back to an integer
        char middleChar = s.charAt(middleIndex);
        return Character.getNumericValue(middleChar);
    }
}

