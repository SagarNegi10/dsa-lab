public class Pattern17{
    public static void main(String [] args){ 
        for(int i = 0; i < 4; i++){
            for (int j = 4 - (i+1); j > 0; j--) {
                System.out.print("  ");
            }
            char ch = 'A';
            for (int k = 0; k < (2*i) + 1; k++) {
                int n = (2*i) + 1;
                if(k >= (n / 2)){
                    System.out.print(ch + " ");
                    ch--;
                }
                else{
                    System.out.print(ch + " ");
                    ch++;
                }
            }
            for (int l = 4 - (i+1); l > 0; l--) {
                System.out.print("  ");
            }
            System.out.println();
        }
    }
}