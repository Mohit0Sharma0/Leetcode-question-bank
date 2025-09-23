public class MoveZeroesTwoPointer {
    public static void moveZeroes(int[] arr) {
        int i = 0, j = 1;

        while (j < arr.length) {
            if (arr[i] == 0 && arr[j] != 0) {
                // Swap
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;

                i++;
                j++;
            } else if (arr[i] != 0) {
                i++;
                j++;
            } else {
                j++;
            }
        }
    }
    public static void main(String[] args) {
        int arr[] = {0, 1, 0, 3, 12};
        moveZeroes(arr);

        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
