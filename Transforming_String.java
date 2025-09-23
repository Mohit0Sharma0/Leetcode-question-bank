
import java.util.*;

public class Transforming_String {
   public static String transform(String s){
    char[] arr = s.toCharArray();
    for(int i =0;i<arr.length;i++){
         
        if(arr[i] == 'z'){
            arr[i] = 'a';
        }
       else if(arr[i] == 'Z'){
            arr[i] = 'A';
        }
        else{
            arr[i] = (char)(arr[i]+1);
        }
       
    }
     String result = new String(arr);
     return result;
   }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        String finalsString = transform(s);
        System.out.println(finalsString);

    }   
}
