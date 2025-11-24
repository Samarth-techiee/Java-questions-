import java.util.Arrays;

public static boolean isAnagram(String a, String b) {
    char[] arr1 = a.toLowerCase().toCharArray();
    char[] arr2 = b.toLowerCase().toCharArray();

    Arrays.sort(arr1);
    Arrays.sort(arr2);

    return Arrays.equals(arr1, arr2);
}