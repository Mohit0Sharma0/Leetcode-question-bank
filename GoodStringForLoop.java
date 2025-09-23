import java.util.ArrayList;

public class GoodStringForLoop {
    public static String makeGood(String s) {
        ArrayList<Character> list = new ArrayList<>();
        for (char c : s.toCharArray()) {
            list.add(c);
        }

        for (int i = 0; i < list.size() - 1; i++) {
            char c1 = list.get(i);
            char c2 = list.get(i + 1);

            if (Math.abs(c1 - c2) == 32) {
                list.remove(i + 1);
                list.remove(i);
                i = Math.max(-1, i - 1);
            }
        }

        StringBuilder sb = new StringBuilder();
        for (char c : list) {
            sb.append(c);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        String s = "aAbBc";
        System.out.println(makeGood(s));
    }
}