// B- O(n) , W- O(n^2) , A - O(n^2)
public class Insertion {
    public static void insertionSort(int [] arr, int n){
        for(int i = 1; i < n; i++){
            int j = i;
            while(j > 0 && arr[j-1] > arr[j]){
                int temp = arr[j-1];
                arr[j-1] = arr[j];
                arr[j] = temp;
                j--;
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
        int [] arr = {14, 9, 15, 12, 6, 8, 13};
        int n = arr.length;
        printArray(arr, n);
        insertionSort(arr, n);
    }
}
