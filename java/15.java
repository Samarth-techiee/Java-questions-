public class Main {

    public static int findStringCode(String input1) {
        int code = 0;

        for (int i = 0; i < input1.length(); i++) {
            char ch = input1.charAt(i);
            code += (int) ch;   // Add ASCII value
        }

        return code;
    }

    public static void main(String[] args) {
        String str = "ABC";
        int result = findStringCode(str);
        System.out.println("String Code = " + result);
    }
}