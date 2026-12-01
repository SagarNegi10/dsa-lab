// B- O(n^2) , W- O(n^2) , A - O(n^2)
public class Selection {
    public static void selectionSort(int [] arr, int n){
        for(int i = 0; i < n-1; i++){
            int min = i;
            for(int j = i+1; j < n; j++){
                if(arr[j] < arr[min]){
                    min = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp;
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
        selectionSort(arr, n);
    }
}
