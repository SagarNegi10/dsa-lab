public class Pattern10{
    public static void main(String [] args){
        for(int i = 0; i < 2*5 -1; i++){
            int stars = i + 1;
            if(i >= 5){
                stars = (2*5) - (i+1);   
            }
            for (int j = 0; j < stars; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}