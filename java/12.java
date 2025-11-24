import java.util.Arrays;
class Solution {

    // Overload this function for Integer array
    public long sum(Integer[] arr) {
        long totalSum = 0;
        if (arr != null) {
            for (Integer number : arr) {
                if (number != null) {
                    totalSum += number;
                }
            }
        }
        return totalSum;
    }

    // Overload this function for String
    public String sum(String str) {
        // For strings, the "sum" operation is concatenation.
        // If the input is a single string, it just returns itself.
        // If you were expecting an array of strings to concatenate,
        // the signature would be different (e.g., String[] strArray).
        // Based on the problem description, it seems to be a single string.
        if (str == null) {
            return "";
        }
        return str;
    }

    // Example usage (this part is not part of the required method but shows how to use it)
    public static void main(String[] args) {
        Solution s = new Solution();

        // Test with Integer array
        Integer[] intArray = {1, 2, 3, 4, 5};
        long arraySum = s.sum(intArray);
        System.out.println("Sum of integer array: " + arraySum); // Output: 15

        Integer[] largeIntArray = {1000000001, 1000000002, 1000000003, 1000000004, 1000000005};
        long largeArraySum = s.sum(largeIntArray);
        System.out.println("Sum of large integer array: " + largeArraySum); // Output: 5000000015

        // Test with String
        String myString = "Hello";
        String concatenatedString = s.sum(myString);
        System.out.println("Concatenated string: " + concatenatedString); // Output: Hello

        String anotherString = "Hackerrank";
        String anotherConcatenatedString = s.sum(anotherString);
        System.out.println("Concatenated string: " + anotherConcatenatedString); // Output: Hackerrank
    }
}