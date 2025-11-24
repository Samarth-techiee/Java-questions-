public static int countVowels(String s) {
    s = s.toLowerCase();
    int count = 0;

    for (char c : s.toCharArray()) {
        if ("aeiou".indexOf(c) != -1)
            count++;
    }
    return count;
}