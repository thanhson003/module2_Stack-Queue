import java.util.Stack;

public class MyStackString {
    public static void main(String[] args) {
        String input = "vui rat java hoc";
        String[] arr = input.split(" ");

        Stack<String> wStack = new Stack<>();
        for (String s : arr) {
            wStack.push(s);
        }
        StringBuilder sb = new StringBuilder();
        while (!wStack.isEmpty()) {
            sb.append(wStack.pop());
            sb.append(" ");
        }
        System.out.println(sb.toString().trim());
    }
}
