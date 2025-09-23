import java.util.*;

public class Expand_String {

    public static String expand(String s){
        char[] arr = s.toCharArray();
        StringBuilder sb = new StringBuilder();
        for(int i = 0;i<arr.length;i++){
            if(i>0){
                sb.append("-");
            }
            int repeat = i+1;
            for(int j = 0;j<repeat;j++){
                sb.append(arr[i]);
            }
        }
        return sb.toString(); 
    }
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        String s = sc.nextLine();
        String result = expand(s);
        System.out.println(result);
    }
}
//.toString();