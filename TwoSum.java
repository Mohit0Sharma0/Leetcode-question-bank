import java.util.*;
public class TwoSum{
public static int[] twosum(int[] arr, int target){
    for(int i=0;i<arr.length;i++){
        for(int j=i+1;j<arr.length;j++){
            if(arr[i]+arr[j] == target){
                return new int[] {arr[i], arr[j]};
            }
        }
    }
     return new int[] {};
}

    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int target = sc.nextInt();
    int n = sc.nextInt();
    int[] arr = new int[n];
    for(int i = 0; i<n; i++){
        arr[i] = sc.nextInt();
    }  
    int[] result = twosum(arr,target);
    if(result.length == 0){
        System.out.println("Pair Not found");
    }
    else{
        System.out.print(result[0]+ " " +result[1]);
    }
    }
}
