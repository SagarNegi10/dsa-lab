public class LeftRotate {
    public static void reverse(int [] arr, int s, int e){
        while(s < e){
            int temp = arr[s];
            arr[s] = arr[e];
            arr[e] = temp;
            s++;
            e--;
        }
    }
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5};
        int n = arr.length;

        // Left Rotate by 1
        // int temp = arr[0];
        // for (int i = 0; i < n-1; i++) {
        //     arr[i] = arr[i+1];
        // }
        // arr[n-1] = temp;

        // K = 3
        // int k = 3;
        // k = k % n;
        // while(k > 0){
        //     int temp = arr[0];
        //     for (int i = 0; i < n-1; i++) {
        //         arr[i] = arr[i+1];
        //     }
        //     arr[arr.length-1] = temp;
        //     k--;
        // }

        // Auxilary Space Used
        // int k = 7;
        // k = k % n;
        // int [] temp = new int[n];
        // for(int i = 0; i < n; i++){
        //     temp[(i+k) % n] = arr[i];
        // }
        // for(int i = 0; i < n; i++){
        //     arr[i] = temp[i];
        // }
        
        // Optimized Reversal 
        int k = 3;
        k = k % n;

        // Left
        // reverse(arr, 0, k-1);
        // reverse(arr, k, n-1);
        // reverse(arr, 0, n-1);

        // Right
        reverse(arr, 0, n-1);
        reverse(arr, 0, k-1);
        reverse(arr, k, n-1);

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
