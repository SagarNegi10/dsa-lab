public class Pattern13{
    public static void main(String [] args){ 
        for(int i = 0; i < 5; i++){
            char n = 'A';
            for (int j = 0; j <= i; j++) {
                System.out.print(n++ + " ");
            }
            System.out.println();
        }
    }
}