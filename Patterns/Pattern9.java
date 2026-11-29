public class Pattern9 {
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5 - (i+1); j++) {
                System.out.print("  ");
            }
            for (int k = 0; k < (2 * i) + 1; k++) {
                System.out.print("* ");
            }
            for (int l = 0; l < 5 - (i+1); l++) {
                System.out.print("  ");
            }
            System.out.println();
        }
        for (int x = 0; x < 5; x++) {
            for (int y = 0; y < x; y++) {
                System.out.print("  ");
            }
            for (int z = (2 * 5) - ((2 * x) + 1); z > 0; z--) {
                System.out.print("* ");
            }
            for (int q = 0; q < x; q++) {
                System.out.print("  ");
            }
            System.out.println();
        }
    }   
}
