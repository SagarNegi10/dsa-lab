public class Pattern20 {
    public static void main(String[] args) {
        for (int i = 0; i < (2*5) - 1; i++) {
            int stars;
            int space;
            if(i >= 5){
                stars = (2*5) - 2 - i;
                space = (2*5) - 2 - (2*stars);
            }
            else{
                stars = i;
                space = (2*5) - 2 - (2*stars);
            }
            for (int j = 0; j <= stars; j++) {
                System.out.print("* ");
            }
            for (int k = 0; k < space; k++) {
                System.out.print("  ");
            }
            for (int l = 0; l <= stars; l++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
