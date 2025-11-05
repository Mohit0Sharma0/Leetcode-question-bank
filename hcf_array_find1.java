import java.math.BigInteger;

public class hcf_array_find1 {
    public static int hcf(int a, int b){
        while(b != 0) {
            int temp = b;
            b = a % b;   // remainder
            a = temp;
        }
        return a;
    }
    public static void main(String []args){
        int[] arr = {2,4,7,4,6,8,9};
        for(int i = 0;i<arr.length;i++){
            for(int j =i+1;j<arr.length;j++){
                if(hcf(arr[i],arr[j]) == 1){
                    System.out.println("(" + arr[i] + ", " + arr[j] + ")");
                }
            }
        }
    }
}
