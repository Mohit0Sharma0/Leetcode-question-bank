// Question: Product Shipment Optimization

// A company wants to ship products packed in boxes. Each box has a weight written on it.
// The company has a rule:

// From the given list of box weights (array), they want to group the boxes into sets of three.

// For each set of three boxes, the heaviest box must always be placed at the end of that set when arranging.

// If the total number of boxes is not a multiple of 3, the leftover boxes (1 or 2) should be left as they are at the end.

// Finally, the company wants to print the final arranged array after applying the rule.

// Input Format:

// First line: integer n (number of boxes)

// Second line: n integers (weights of boxes)

// Output Format:

// Final arranged array after applying the company’s rule.

// Example 1:

// Input:

// 7  
// 5 3 9 1 6 8 2


// Step 1: Split into groups of 3

// [5, 3, 9]

// [1, 6, 8]

// [2] (leftover)

// Step 2: In each group, put the heaviest at the end

// [5, 3, 9] → [5, 3, 9] (already correct)

// [1, 6, 8] → [1, 6, 8] (already correct)

// [2] → stays as it is

// Final Output:

// 5 3 9 1 6 8 2

// Example 2:

// Input:

// 6  
// 4 7 2 9 1 3


// Step 1: Split into groups of 3

// [4, 7, 2]

// [9, 1, 3]

// Step 2: Put heaviest at the end

// [4, 7, 2] → [4, 2, 7]

// [9, 1, 3] → [1, 3, 9]

// Final Output:

// 4 2 7 1 3 9
import java.util.*;
public class gpt_array{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i = 0;i<arr.length;i++){
           arr[i] = sc.nextInt();
        }
        for(int i  = 0;i<arr.length;i++){
            
        }

    }
}