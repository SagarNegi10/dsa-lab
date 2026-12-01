public class SecondLargest {
    public static void main(String[] args) {
        int [] arr = {4,5,6,9,8,2,5,6,8};
        int max = arr[0];
        int sl = -1;
        for(int i = 1; i < arr.length; i++){
            if(arr[i] > max){
                sl = max;
                max = arr[i];
            }
            else if(arr[i] < max && arr[i] > sl){
                sl = arr[i];
            }
        }
        System.out.println(sl);
    }
}
