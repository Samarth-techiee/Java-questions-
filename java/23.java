public static boolean isArmstrong(int n) {
    int original = n, sum = 0;

    while (n > 0) {
        int d = n % 10;
        sum += d * d * d;
        n /= 10;
    }

    return sum == original;
}