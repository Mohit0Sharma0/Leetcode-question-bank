import java.util.Scanner;

public class sum_all_subarray {

    public static int sum(int[] arr){
        int sum = 0;
        for(int i = 0;i<arr.length;i++){
            for(int j = i;j<arr.length;j++){
                sum += arr[j];
            }
        }
        for(int i = 0;i<arr.length;i++){
            sum+=arr[i];
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        int result  = sum(arr);
        System.out.println(result);
    }
}
