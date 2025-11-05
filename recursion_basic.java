public class recursion_basic {
    public static int factorial(int a) {
        if (a == 0) return 1;  // base case
        return a * factorial(a - 1); // recursive call
    }

    public static void main(String[] args) {
        int a = 7;
        int result = factorial(a);
        System.out.println(result);
    }
}
