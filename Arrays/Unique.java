import java.util.*;

public class Unique {
    public static void main(String[] args) {
        int [] arr = {1,1,2,2,4,4,5,5,6};
        int n = arr.length;

        // int [] freq = new int[n];
        // Arrays.fill(freq, 0);
        // for (int i = 0; i < n; i++) {
        //     freq[arr[i]]++;
        // }
        // for (int i = 1; i < freq.length; i++) {
        //     if(freq[i] == 1){
        //         System.out.println(i);
        //     }
        // }

        HashMap <Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            if(map.containsKey(arr[i])){
                map.put(arr[i], map.get(arr[i]) + 1);
            }
            else{
                map.put(arr[i], 1);
            }
        }
        boolean unique = false;
        for(Map.Entry <Integer, Integer> e : map.entrySet()){
            if(e.getValue() == 1){
                System.out.println(e.getKey());
                unique = true;
            }
        }
        if(unique == false){
            System.out.println("No unique Elements");
        }
    }
}
