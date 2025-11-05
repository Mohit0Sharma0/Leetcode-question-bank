import java.util.Scanner;

public class no{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int inputs = sc.nextInt();
        int sum = 0;
       
        while(inputs-->0){
            int Tc = sc.nextInt();
            int Tb = sc.nextInt();
            sum += (4*Tc) + (2*Tb);
        }
        System.out.println(sum);

    }
}
