public class Armstrong {
    public static int countDigit(int n){
        int count = 0;
        while (n > 0) {
            n = n / 10;
            count++;
        }
        return count;
    }
    public static void main(String[] args) {
        int n = 153;
        int num = n;
        int pow = countDigit(n);
        int res = 0;
        while(n > 0){
            int rem = n % 10;
            res = res + Math.powExact(rem, pow);
            n = n / 10;
        }
        if(num == res){
            System.out.println("Armstrong Number");
        }
        else{
            System.out.println("Not a Armstrong Number");
        }
    }    
}
