public class LinearSearch {
    public static int ls(int [] arr, int target){
        int index = -1;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == target){
                index = i;
            }
        }
        return index;
    }
    public static void main(String[] args) {
        int [] arr = {4, 5, 9, 6, 2, 7};
        System.out.println(ls(arr, 2));
    }
}