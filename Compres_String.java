import java.util.*;
public class Compres_String{
    public static char[] compress(char[] chars) {
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i = 0;i<chars.length;i++){
            map.put(chars[i],map.getOrDefault(chars[i],0)+1);
        }
        StringBuilder sb = new StringBuilder();
        for(char key : map.keySet()){
            sb.append(key);
        }
        for(int value : map.values()){
            sb.append(value);
        }
        String s1 = sb.toString();
        char[] arr = s1.toCharArray();
        return arr;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        char[] chars = s.toCharArray();
        char[] result = compress(chars);
        for(char i : result){
            System.out.print(i+" ");
        }
    }
}