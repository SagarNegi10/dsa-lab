import java.util.ArrayList;

public class UnionArray {
    public static void main(String[] args) {
        int[] arr1 = {1, 1, 2, 2, 3, 4, 5, 9};
        int[] arr2 = {1, 2, 3, 3, 6, 7, 8};

        int n = arr1.length;
        int m = arr2.length;

        ArrayList<Integer> list = new ArrayList<>();

        int i = 0;
        int j = 0;

        while (i < n && j < m) {

            if (arr1[i] <= arr2[j]) {

                if (list.size() == 0 ||
                    list.get(list.size() - 1) != arr1[i]) {
                    list.add(arr1[i]);
                }
                i++;

            } else {

                if (list.size() == 0 ||
                    list.get(list.size() - 1) != arr2[j]) {
                    list.add(arr2[j]);
                }
                j++;
            }
        }

        while (i < n) {
            if (list.size() == 0 ||
                list.get(list.size() - 1) != arr1[i]) {
                list.add(arr1[i]);
            }
            i++;
        }

        while (j < m) {
            if (list.size() == 0 ||
                list.get(list.size() - 1) != arr2[j]) {
                list.add(arr2[j]);
            }
            j++;
        }

        System.out.println(list);
    }
}