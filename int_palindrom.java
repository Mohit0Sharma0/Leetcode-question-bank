import java.util.Scanner;

public class int_palindrom {
    public static void main(String[] args) {
       int n = 1231;
       String s = String.valueOf(n);
       StringBuilder sb = new StringBuilder(s);
       
       if( sb.reverse().toString().equals(s)){
        System.out.print("yes");
       }
       else{
        System.out.print("no");
       }
    } 
}
