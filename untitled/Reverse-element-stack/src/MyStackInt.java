import java.util.Stack;
import java.util.Arrays;
public class MyStackInt {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < arr.length; i++) {
            stack.push(i);
        }
        for (int i = 0; i < arr.length; i++) {
            arr[i] = stack.pop();
        }
        System.out.println("Mảng sau khi đảo ngược: " + Arrays.toString(arr));
    }
}
