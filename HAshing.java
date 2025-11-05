import java.util.*;
public class HAshing {
    public static void main(String[] args){
        int arr[] = {2,3,4,2,8,6,8,3,2,2,3,4,5,9};
        HashSet<Integer> set = new HashSet<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        Scanner sc = new Scanner(System.in);
         for(int i : arr){
         map.put(i,map.getOrDefault(i,0)+1);
         set.add(i);
        }
        System.out.println("KEY");
        for(int key : map.keySet()){
            System.out.print(key+ " ");
        }
        System.out.println("\nVALUE");
        for(int value : map.values()){
            System.out.print(value+ " ");
        }
         System.out.println("\nSET");
        for(int i : set){
            System.out.print(i+ " ");
        }
         for(int i : arr){
            if(map.get(i) == 2){
                System.out.print(i);
            }
    }
}
