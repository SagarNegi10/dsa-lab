public class Pattern11 {
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            int start;
            if(i % 2 == 0){
                start = 1;
            }
            else{
                start = 0;
            }
            for (int j = 0; j < i+1; j++) {
                System.out.print(start + " ");
                start = 1 - start;
            }
            System.out.println();
        }
    }
}
