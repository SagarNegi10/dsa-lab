public class MissingNumber {
    public static void main(String[] args) {
        int [] arr = {3,4,5,7};

        // 0 to n
        // int sum = n * (n + 1) / 2;
        // int n = 5;

        // Range (L - R)
        int l = 3, r = 7;
        int sum = (l + r) * (r - l + 1) / 2;
        int res = 0;
        for (int i = 0; i < arr.length; i++) {
            res += arr[i];
        }
        System.out.println(sum - res);
    }
}