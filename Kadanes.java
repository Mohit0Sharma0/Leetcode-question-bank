import java.util.*;
public class Kadanes{
 
    public static int maxsubrray(int[] arr){
        int sum = 0;
        int max = Integer.MIN_VALUE;
        for(int i =0;i<arr.length;i++){
            sum += arr[i];
            if(sum>max){
                max = sum;
            }
            if(sum<0){
                sum = 0;
            }
        }
        return max;
    } 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Number of Element you want to -" );
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("ELEMENTS IN ARRAY");
        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int result = maxsubrray(arr);
        System.out.println("MAX SUM - "+ result);
        sc.close();
    }
}