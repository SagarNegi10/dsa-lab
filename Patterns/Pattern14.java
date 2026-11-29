public class Pattern14{
    public static void main(String [] args){ 
        for(int i = 0; i < 4; i++){
            for (int j = 0; j <= i; j++) {
                System.out.print(j+1 + " ");
            }
            for (int j = 0; j < (2*4) - (2 * (i+1)); j++) {
                System.out.print("  ");
            }
            for (int l = i; l >= 0; l--) {
                System.out.print(l+1 + " ");
            }
            System.out.println();
        }
    }
}