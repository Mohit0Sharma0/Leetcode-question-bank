import java.util.*;

public class good_bad {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        char[] arr = s.toCharArray();

        int count = 0;        // current streak length
        int maxCount = 0;     // max streak length
        int start = -1;       // start index of max streak
        int end = -1;         // end index of max streak

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 'm') {
                count++;
                if (count > maxCount) {
                    maxCount = count;
                    start = i - count + 1; // update starting index
                    end = i;               // update ending index
                }
            } else {
                count = 0; // reset streak when not 'm'
            }
        }

        System.out.println(start + " " + end);
    }
}
