public class Pattern21 {
    public static void main(String[] args) {
        // for (int i = 0; i < 4; i++) {
        //     int stars;
        //     int space;
        //     if(i == 0 || i == 4-1){
        //         stars = 4-2;
        //         space = 0;
        //     }
        //     else{
        //         stars = 1;
        //         space = 4-2;
        //     }
        //     for (int j = 0; j < stars; j++) {
        //         System.out.print("* ");
        //     }
        //     for (int k = 0; k < space; k++) {
        //         System.out.print("  ");
        //     }
        //     for (int l = 0; l < stars; l++) {
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if(i == 0 || j == 0 || i == 4-1 || j == 4-1){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
