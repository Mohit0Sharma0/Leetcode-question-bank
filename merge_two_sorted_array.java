import java.util.*;

public class merge_two_sorted_array {
    public static void merge(int arr[], int arr1[]) {
        List<Integer> list = new ArrayList<>();
        int i = 0, j = 0;

        // Merge arrays while both have elements
        while (i < arr.length && j < arr1.length) {
            if (arr[i] < arr1[j]) {
                list.add(arr[i]);
                i++;
            } else if (arr[i] > arr1[j]) {
                list.add(arr1[j]);
                j++;
            } else { 
                list.add(arr[i]);
                list.add(arr1[j]);
                i++;
                j++;
            }
        }
        while (i < arr.length) {
            list.add(arr[i]);
            i++;
        }
        while (j < arr1.length) {
            list.add(arr1[j]);
            j++;
        }
        for (int num : list) {
            System.out.print(num + " ");
        }
    }
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int[] arr1 = {4, 5, 6, 7};
        merge(arr, arr1);
    }
}
