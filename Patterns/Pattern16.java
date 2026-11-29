public class Pattern16{
    public static void main(String [] args){ 
        char n = 'A';
        for(int i = 0; i < 5; i++){
            for (int j = 0; j < i+1; j++) {
                System.out.print(n + " ");
            }
            n++;
            System.out.println();
        }
    }
}