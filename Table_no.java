
import java.util.*;
public class Table_no {
  public static void table(int n){
    int count = 1;
    for(int i = 0;i<=10;i++){
        if(count <=10){
            System.out.print(n*count + " ");
            count++;
        }
    }
}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        table(n);
    }  
}
