import java.util.Stack;

public class stack {
    public static void main(String[] args) {
        int[] arr = {2,4,5,7,5,4,2,34};
        Stack<Integer> stack = new Stack<>();
        for(int i =0;i<arr.length;i++){
            stack.push(arr[i]);
        }
        System.out.println(stack.peek());   

    }
    
}
