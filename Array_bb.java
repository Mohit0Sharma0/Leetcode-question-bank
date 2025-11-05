import java.util.Scanner;

public class Array_bb{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();  
        } 
        int count = 0;
        for(int i = 0; i < arr.length; i++) {
         for(int j = 0 ; j < arr.length; j++) {
                if(arr[j] == arr[i]/2){
                    count++;
                }
        }
    }
    System.out.println(count);
}
}