
import java.util.Scanner;

public class isstring_prime {
    public static boolean isPrime(int num){
       
        for(int i = 2;i<num;i++){
            if(num%i == 0){
                return false;
            }
        }
        return true;
    }
            
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int ascii_sum = 0;
        int n = s.length();
        for(int i = 0;i<s.length();i++){
           ascii_sum += s.charAt(i);
        }
        boolean len = isPrime(n);
        boolean sum = isPrime(ascii_sum);
        if(len && sum ){
            System.out.println("prime");
        }
       else{
        System.out.println("non prime");
       }
    }
}
