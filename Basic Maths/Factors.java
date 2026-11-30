public class Factors {
    public static int gcd(int x, int y) {
        if (y == 0) {
            return x;
        }
        return gcd(y, x % y);
    }
    public static int lcm(int x, int y) {
        return (x * y) / gcd(x, y);
    }
    public static void main(String[] args) {
        int x = 20;
        int y = 15;
        System.out.println(gcd(x, y));
        System.out.println(lcm(x, y));
    }
}
