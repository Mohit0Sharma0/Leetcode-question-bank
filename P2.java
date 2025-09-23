import java.util.*;
public class P2 {
    public static void main(String[] args) {
        
        String s="abc#ab#acd#mohit#sharma";

        String[] arr=s.split("#");

        StringBuilder sb=new StringBuilder();

        for(int i=0;i<arr.length-1;i++){
            sb.append("#");
        }
        for(int i=0;i<arr.length;i++){
            sb.append(arr[i]);
        }
        System.out.println(sb.toString());
    }
}