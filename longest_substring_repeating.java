public class longest_substring_repeating {
    public static void main(String[] args) {
        String s = "mmmmmmmm";
        char[] arr  =s.toCharArray();
        int count = 0;
        for(int i = 1;i<arr.length;i++){
           if(arr[i] != arr[i-1]){
            count++;
           }
        }
        System.out.print(count);
    }
}
