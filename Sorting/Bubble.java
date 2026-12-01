// B- O(n) , W- O(n^2) , A - O(n^2)
public class Bubble {
    public static void bubbleSort(int [] arr, int n){
        for(int i = n-1; i > 0 ; i--){
            boolean didSwap = false;
            for(int j = 0; j < i; j++){
                if(arr[j] >= arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    didSwap = true;
                }
            }
            if (didSwap == false) {
                break;
            }
            printArray(arr, n);      
        }
    }
    public static void printArray(int [] arr, int n){
        for(int i = 0; i < n; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int [] arr = {13, 46, 24, 52, 20, 9};
        int n = arr.length;
        printArray(arr, n);
        bubbleSort(arr, n);
    }
}
