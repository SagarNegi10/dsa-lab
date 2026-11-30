import java.util.*;
public class HMaps {
    public static void main(String[] args) {
        // HashMap <String, Integer> map = new HashMap<>();
        // map.put("India", 120);
        // map.put("USA", 100);
        // map.put("China", 140);
        // System.out.println(map);

        // if(map.containsKey("China")){
        //     System.out.println("present");
        // }
        // else{
        //     System.out.println("Not Present");
        // }

        // if(map.containsKey("Italy")){
        //     System.out.println("present");
        // }
        // else{
        //     System.out.println("Not Present");
        // }

        // System.out.println(map.get("China"));
        // System.out.println(map.get("France"));

        // for(Map.Entry<String, Integer> e : map.entrySet()){
        //     System.out.println(e.getKey());
        //     System.out.println(e.getValue());
        // }

        // Count Frequency Using HashMap
        HashMap <Character, Integer> map = new HashMap<>();
        String str = "sagar negi";
        for (int i = 0; i < str.length(); i++) {
            if(str.charAt(i) == ' '){
                i++;
                continue;
            }
            if(map.containsKey(str.charAt(i))){
                map.put(str.charAt(i), map.get(str.charAt(i)) + 1);
            }
            else{
                map.put(str.charAt(i), 1);
            }
        }
        System.out.println(map);
        System.out.println("Frewuency of s: " + map.get('s'));
    }
}