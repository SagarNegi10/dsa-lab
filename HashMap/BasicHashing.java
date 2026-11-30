public class BasicHashing {
    public static void main(String[] args) {
        int [] arr = {5, 6, 7, 1, 3, 4, 5, 5, 7};
        int [] freq = new int[arr.length-1];
        for (int i = 0; i < arr.length; i++) {
            freq[arr[i]]++;
        }
        for (int i = 0; i < freq.length; i++) {
            System.out.println(i + " frequency:"+ freq[i]);
        }
    }
}