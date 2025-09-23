import java.util.*;
public class DIf_freq {

    public static int diff(String s){
        char[] arr = s.toCharArray();
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i = 0;i<arr.length;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        int minfreq = Integer.MAX_VALUE;
        int maxFreq = Integer.MIN_VALUE; 
        for(int freq : map.values()){
            maxFreq  = Math.max(maxFreq, freq);
            minfreq =  Math.min(minfreq,freq); 
        }
        int finaldiff = maxFreq-minfreq;
        return finaldiff;
    }public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(diff(s));
    } 
}
