import java.util.*;
  public class xor_array {
    public static void xor(int[] arr){
    List<Integer> list = new ArrayList<>();
    for (int i =1;i<arr.length;i++){
    int op = arr[i]^arr[i-1];
        list.add(op);
    } 
    int result = 0;  
    for(int i : list){
        result ^= i;
    }
    System.out.println(result);
   } 
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        xor(arr);
}
}