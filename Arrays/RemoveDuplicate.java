import java.util.ArrayList;

public class RemoveDuplicate {
    public static void main(String[] args) {
        int [] arr = {1,1,1,2,2,3,3};
        int n = arr.length;
        ArrayList <Integer> list = new ArrayList<>();
        list.add(arr[0]);
        int i = 0;
        int j = 1;
        while (i < n-1 && j < n) {
            if(arr[i] != arr[j]){
                list.add(arr[j]);
                i = j;
                j = i + 1;
            }
            j++;
        }
        System.out.println(list);
    }
}
