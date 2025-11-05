public class rotate_array_k {
   
      public static void rotate(int[] arr, int left, int right){
        while(left<right){
            int temp = 0;
            temp = arr[right];
            arr[right] = arr[left];
            arr[left] = temp;
            left++;
            right--;
        }
      }
      public static void rotate1(int[] arr, int k){
        int n = arr.length;
        k = k%n;
        rotate(arr, 0,n-1);
        rotate(arr, 0,k-1);
        rotate(arr, k, n-1);
      }

    public static void main(String[] args) {
        int[] arr = {2,4,8,9,1,5};
        int k =3;
        rotate1(arr, k);
        for (int num : arr) {
            System.out.print(num + " ");
    }
}
}
