import java.util.*;
public class Missing_ch{
    public static char missingch(String send, String rec){
        char[] arr = send.toCharArray();
        char[] arr1 = rec.toCharArray();
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i = 0;i<arr.length;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        for(int i = 0;i<arr1.length;i++){
            if(map.containsKey(arr1[i])){
                 map.put(arr1[i], map.get(arr1[i]) - 1); // bsdki bahut immportant line hai..
            }
        }
            for(char c : map.keySet()){
             if(map.get(c)>0){
                return c;
            }
        }
        return 0;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String send = sc.nextLine();
        String rec = sc.nextLine();
        char missing = missingch(send, rec);
        System.out.print(missing);
    }
}