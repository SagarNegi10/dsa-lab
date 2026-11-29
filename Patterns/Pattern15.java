public class Pattern15{
    public static void main(String [] args){ 
        for(int i = 0; i < 5; i++){
            char n = 'A';
            for (int j = 5; j > 0 + i; j--) {
                System.out.print(n++ + " ");
            }
            System.out.println();
        }
    }
}