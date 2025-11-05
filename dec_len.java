public class dec_len{
public static void main(String[] args) {
    int arr[] ={1,2,3,5,4};
    int current_length =1;
    int maxLen = 1;
    for(int i =1;i<arr.length;i++){
          if(arr[i-1]>arr[i]){
            current_length++;
            maxLen = Math.max(maxLen, current_length);
          }
        }
    
     System.out.println(maxLen);
}
}