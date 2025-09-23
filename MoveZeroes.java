import java.util.Scanner;

public class MoveZeroes {
    public static int[] movezero(int[] arr){
    int count = 0;
    for(int i = 0;i<arr.length;i++){
        if(arr[i] != 0){
        arr[count++] = arr[i];
        }
    }
        while(count<arr.length){
            arr[count++] = 0;
        }
    
    return arr;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int[] result = movezero(arr);
        for(int i =0;i<result.length;i++){
            System.out.println(result[i]);
        }

    }
    
}
