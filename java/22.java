import java.util.*;

public static int[] removeDuplicates(int[] arr) {
    Set<Integer> set = new LinkedHashSet<>();

    for (int n : arr) {
        set.add(n);
    }

    int[] result = new int[set.size()];
    int i = 0;

    for (int n : set) {
        result[i++] = n;
    }

    return result;
}