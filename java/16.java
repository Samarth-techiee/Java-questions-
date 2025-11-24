public int isPalindrome(String input1) {

    // Convert to lowercase to ignore case differences
    String cleanedString = input1.toLowerCase();

    int left = 0;
    int right = cleanedString.length() - 1;

    // Compare characters from both ends
    while (left < right) {
        if (cleanedString.charAt(left) != cleanedString.charAt(right)) {
            return 1; // NOT a palindrome
        }
        left++;
        right--;
    }

    return 2; // It IS a palindrome
}