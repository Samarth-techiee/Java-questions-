 import java.util.*;

class Arithmetic {
    
    // Method 1: Handle Integer array
    public Integer sum(Integer[] ints) {
        int total = 0;
        // Sum up all integers in the array
        for (Integer num : ints) {
            total += num;
        }
        return total;
    }

    // Method 2: Handle String array (Concatenation)
    public String sum(String[] strings) {
        StringBuilder sb = new StringBuilder();
        // Concatenate all strings in the array
        for (String s : strings) {
            sb.append(s);
        }
        return sb.toString();
    }
}