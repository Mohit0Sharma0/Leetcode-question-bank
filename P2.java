public class P2 {
    public static void main(String[] args) {
        String s="abc#ab#acd#mohit#sharma#";
        StringBuilder sb = new StringBuilder();
        for(char i = 0;i<s.length();i++){
            if(s.charAt(i) == '#'){
              sb.append(s.charAt(i));
            }
        }
         for(char i = 0;i<s.length();i++){
            if(s.charAt(i) != '#'){
              sb.append(s.charAt(i));
            }
        } 
        System.out.println(sb);
    }
}

        // String[] arr=s.split("#");
        
        // for(int i=0;i<arr.length-1;i++){
        //     sb.append("#");
        // }
        // for(int i=0;i<arr.length;i++){
        //     sb.append(arr[i]);
        // }
