import java.util.Scanner;

public class MajorityElement {
    public static int majorityelement(int[] arr){
        int freq = 0;
        int ans = 0;
        for(int i = 0 ; i<arr.length;i++){
            if(freq == 0){
                ans = arr[i];
            }
            if(ans == arr[i]){
                freq++;

            }
            else{
                freq--;
            }
        }
        return ans;
    }

    public static void main(String []args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();  
        }
        int result = majorityelement(arr);
        System.out.print(result);
    }
}
