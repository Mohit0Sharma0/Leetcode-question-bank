
public class occurance_count {
    public static void main(String[] args) {
        HashMap<Integer,Integer> map = new LinkedHashMap<>();
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i =0;i<n;i++){
            arr[i] = sc.nextInt();  
        } 
        for(int i = 0;i<arr.length;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        List<Integer> keys = new ArrayList<>(map.keySet());
        Collections.sort(keys);
        for (int key : keys) {
            System.out.println(key + " occurs " + map.get(key) + " times");
        }
      
        
    }
}
