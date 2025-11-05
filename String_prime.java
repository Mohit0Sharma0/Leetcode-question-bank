public class String_prime {
    public static boolean isPrime(int sum){
        for(int i = 2;i*i<sum;i++){
            if(sum%i == 0){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args){
        String str = "abc abd abt";
        String[] arr = str.split(" ");
        for(int i = 0;i<arr.length;i++){
            String s = arr[i];
            int sum = 0;
            for(int j = 0;j<s.length();j++){
                 sum += s.charAt(j);
            }
            if(isPrime(sum)){
                System.out.print(arr[i]);
            }
        }
    }
}
