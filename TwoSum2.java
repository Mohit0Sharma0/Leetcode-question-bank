import java.util.*;

public class TwoSum2{
    public static int[] twosum(int[] arr, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            int complement = target - arr[i];  
            if (map.containsKey(complement)) {
                return new int[] {arr[map.get(complement)], arr[i]};
            }
            map.put(arr[i], i);
        }
        return new int[] {}; // no pair found
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int target = sc.nextInt();
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int[] result = twosum(arr, target);

        if (result.length == 0) {
            System.out.println("Pair Not found");
        } else {
            System.out.println("Pair found: " + result[0] + " and " + result[1]);
        }
    }
}
