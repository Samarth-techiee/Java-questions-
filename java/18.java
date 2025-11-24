import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter how many numbers you want: ");
        int n = sc.nextInt();

        int a = 0, b = 1;

        if (n <= 0) {
            System.out.println("Enter a positive number.");
        } 
        else if (n == 1) {
            System.out.println(a);
        }
        else {
            System.out.print(a + " " + b);  // print first two numbers

            for (int i = 3; i <= n; i++) {
                int c = a + b;
                System.out.print(" " + c);
                a = b;     // move forward
                b = c;
            }
        }
    }
}