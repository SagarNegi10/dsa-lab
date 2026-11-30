public class Pattern22 {
    public static void main(String[] args) {
        int n = 4;
        int len = (2*n)-1;
        for (int i = 0; i < len; i++) {
            for (int j = 0; j < len; j++) {
                int top = i;
                int left = j;
                int right = len - 1 - i;
                int down = len - 1 - j;
                System.out.print(n - (Math.min(Math.min(Math.min(top, left), right), down)) + " ");
            }
            System.out.println();
        }
    }
}
