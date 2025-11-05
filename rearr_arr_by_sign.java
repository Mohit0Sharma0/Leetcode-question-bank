import java.util.Scanner;

public class rearr_arr_by_sign {
    public static int[] rearrange(int[] arr){
        int pos = 0;
        int neg = 1;
        int result[] = new int[arr.length];
         for (int num : arr) {
            if (num > 0) {
                result[pos] = num;
                pos += 2;
            } else {
                result[neg] = num;
                neg += 2;
            }
        }
        
        return result;
    }
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();  
        } 
        int finall[] = rearrange(arr);
        for (int i = 0; i < finall.length; i++) {
            System.out.print(finall[i] + " ");
        }
    }
}
