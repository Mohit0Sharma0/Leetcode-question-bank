import java.util.*;

public class Range_Prime {

    public static ArrayList<Integer> prime_no(int num){
        ArrayList<Integer> prime = new ArrayList<>();  
           for(int i = 0;i<=num;i++){
            if(isprime(i)){
            prime.add(i);
            }
        }
        return prime;
    }

    public static boolean isprime(int num){
        if(num<2) return false;
        for(int i =2;i*i<=num;i++){
            if(num%i == 0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt(); 
        ArrayList<Integer> result = new ArrayList<>();
        result = prime_no(num);
        for(int i : result){
            System.out.print(i+" ");
        }
    }
    
}
