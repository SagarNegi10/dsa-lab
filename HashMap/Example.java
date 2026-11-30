public class Example {
    public static void main(String[] args) {
        // Count frequency of 5;
        int [] arr = {5, 6, 7, 1, 3, 4, 5, 5, 7};
        int n = 0;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] == 5){
                n++;
            }
        }
        System.out.println(n);
    }
}