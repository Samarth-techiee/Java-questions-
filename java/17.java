import java.util.*;

public class Main {

    // Function to count unique digits
    public static int uniqueDigitCount(int n) {
        Set<Integer> set = new HashSet<>();

        while (n > 0) {
            int digit = n % 10; // extract last digit
            set.add(digit);
            n = n / 10; // remove last digit
        }
        return set.size(); // number of unique digits
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        int result = uniqueDigitCount(num);
        System.out.println(result);
    }
}