public class Pattern8{
    public static void main(String [] args){
        for(int i = 0; i < 5; i++){
            for (int j = 0; j < i ; j++) {
                System.out.print("  ");
            }
            for (int k = (2*5) - ((2*i)+1); k > 0 ; k--) {
                System.out.print("* ");
            }
            for (int m = 0; m < i; m++) {
                System.out.print("  ");
            }
            System.out.println();
        }
    }
}