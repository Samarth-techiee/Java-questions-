import java.util.*;

class Arithmetic {
    
    // Method 1: Accepts an Integer array and returns the sum
    public Integer sum(Integer[] ints) {
        int total = 0;
        // Loop through the array to calculate the sum
        for (int i = 0; i < ints.length; i++) {
            total += ints[i];
        }
        return total;
    }

    // Method 2: Accepts a String array and returns the concatenated string
    // This is the "Overloaded" method required by the problem
    public String sum(String[] strings) {
        String result = "";
        // Loop through the array to join the strings
        for (int i = 0; i < strings.length; i++) {
            result += strings[i];
        }
        return result;
    }
}