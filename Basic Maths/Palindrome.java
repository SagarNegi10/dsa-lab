public class Palindrome {
    public static void main(String[] args) {
        int n = 445544;
        int num = n;
        int rev = 0;
        while(n > 0){
            int rem  = n % 10;
            rev = (rev * 10) + rem; 
            n = n /10;
        }
        if(num == rev){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not a Plaindrome");
        }
    }    
}
