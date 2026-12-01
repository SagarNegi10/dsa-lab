// Best - O(n log n)
// Average - O(n log n)
// Worst - O(n²)
public class QuickSort {
    public static void quickSort(int [] arr, int s, int e){
        if(s >= e){
           return; 
        }
        int p = pivot(arr, s, e);
        quickSort(arr, s, p-1);
        quickSort(arr, p+1, e);
    }
    public static int pivot(int [] arr, int s, int e){
        int p = arr[s];
        int j = s;
        for(int i = s+1; i <= e; i++){
            if(arr[i] < p){
                j++;
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }
        int temp = arr[j];
        arr[j] = p;
        arr[s] = temp;
        return j;
    }
    public static void printArray(int [] arr, int n){
        for(int i = 0; i < n; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int [] arr = {5, 3, 2, 7, 9, 4};
        int n = arr.length;
        quickSort(arr, 0 , n-1);
        printArray(arr, n);
    }
}
