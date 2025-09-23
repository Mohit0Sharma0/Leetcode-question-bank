import java.util.*;
public class Best_Time_to_Buy_and_Sell_Stock {
    public static int maxprofit(int[] arr){
        int purchase = Integer.MAX_VALUE;
        int profit = 0;
        for(int i =0;i<arr.length;i++){
            if(arr[i]<purchase){
                purchase = arr[i];
            }
            else if(arr[i] - purchase > profit){
                profit = arr[i] - purchase;
            }
        }
        return profit;
    }
    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i =0;i<n;i++){0.210
            arr[i] = sc.nextInt();  
        }
        int result = maxprofit(arr);
        System.out.print(result);
    }  
}
