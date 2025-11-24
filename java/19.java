import java.util.Scanner;

public class FactorialLogic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int fact = 1;

        if (n < 0) {
            System.out.println("Factorial is not possible for negative numbers.");
        } else {
            for (int i = 1; i <= n; i++) {
                fact = fact * i;   // multiplying step
            }
            System.out.println("Factorial of " + n + " is: " + fact);
        }
    }
}