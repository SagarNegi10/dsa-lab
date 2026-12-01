public class Prime {
    public static void main(String[] args) {
        int n = 25;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if(n % i == 0){
                System.out.println("Not a Prime Number");
                return;
            }
        }
        System.out.println("Prime Number");
    }
}