// Best - O(n log n)
// Average - O(n log n)
// Worst - O(n log n)
// Auxiliary Space - O(n)
public class MergeSort {
    public static void mergeSort(int [] arr, int s, int e){
        if(s >= e){
           return; 
        }
        int mid = s + (e - s) / 2;
        mergeSort(arr, s, mid);
        mergeSort(arr, mid+1, e);
        merge(arr, s, mid, e);
    }
    public static void merge(int [] arr, int s, int mid, int e){
        int i = s;
        int j = mid + 1;
        int k = 0;
        int [] temp = new int[(e - s) + 1];
        while(i <= mid && j <= e){
            if(arr[i] < arr[j]){
                temp[k++] = arr[i++];
            }
            else{
                temp[k++] = arr[j++];
            }
        }
        while(i <= mid){
            temp[k++] = arr[i++];
        }
        while(j <= e){
            temp[k++] = arr[j++];
        }
        for(int l = 0; l < temp.length; l++){
            arr[s+l] = temp[l];
        }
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
        mergeSort(arr, 0 , n-1);
        printArray(arr, n);
    }
}
