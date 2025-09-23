import java.util.*;

public class ContainsDuplicate {

    public static boolean containsduplicate(int[] arr){
        HashSet<Integer> set = new HashSet<>();
        for(int i=0;i<arr.length;i++){
            if(set.contains(arr[i])){
                return true;
            }
            set.add(arr[i]);
        }
        return false;
    }
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int[] arr = new int[n];
    for(int i = 0; i<n; i++){
        arr[i] = sc.nextInt();
    }  
    boolean result = containsduplicate(arr);
    System.out.println((result));
    
}
}
