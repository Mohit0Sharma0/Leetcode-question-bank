import java.util.*;
public class RemoveDuplicate {
    public static int[] removeduplicate(int[] arr){
        if(arr.length == 0) return arr;
        int p = 0;
        for(int q = 1;q<arr.length;q++){
            if(arr[q] != arr[p]){
                p++;
                arr[p] = arr[q];   
            }
        }
     return Arrays.copyOf(arr, p+1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();  
        } 
    int[] result = removeduplicate(arr);
    for(int i = 0;i<result.length;i++){
        System.out.print(result[i]);
    }
    }    
}
