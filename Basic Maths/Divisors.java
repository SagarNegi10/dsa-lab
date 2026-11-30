import java.util.ArrayList;
public class Divisors {
    public static void main(String[] args) {
        int n = 36;
        ArrayList <Integer> list = new ArrayList<>();
        for (int i = 1; i <= Math.sqrt(n); i++) {
            if(n % i == 0){
                list.add(i);
                if(i != n/i){
                    list.add(n/i);
                }
            }
        }
        list.sort(null);
        System.out.println(list);
    }
}
