class Arithmetic {

    // For Integer array
    Integer sum(Integer[] arr) {
        int total = 0;
        for (int x : arr) {
            total += x;
        }
        return total;
    }

    // Overloaded for String array
    String sum(String[] arr) {
        StringBuilder sb = new StringBuilder();
        for (String s : arr) {
            sb.append(s);
        }
        return sb.toString();
    }
}

public class Solution {
    public static void main(String args[]) throws Exception {
        Scanner sc = new Scanner(System.in);
        Arithmetic a = new Arithmetic();

        String type = sc.nextLine().trim();   // "Integer" or "String"
        int n = Integer.parseInt(sc.nextLine().trim());

        if (type.equals("Integer")) {
            Integer[] arr = new Integer[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            System.out.println(a.sum(arr));
        } else {
            String[] arr = new String[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.next();
            }
            System.out.println(a.sum(arr));
        }
    }
}