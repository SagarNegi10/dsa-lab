public class SecondMax{
    public static void main(String[] args) {
        int [] arr = {4, 5, 9, 3, 7, 5, 2};
        int max;
        int sMax;
        if(arr[0] > arr[1]){
            max = arr[0];
            sMax = arr[1];
        }
        else{
            max = arr[1];
            sMax = arr[0];
        }
        for (int i = 2; i < arr.length; i++) {
            if(arr[i] > sMax){
                if(arr[i] > max){
                    sMax = max;
                    max = arr[i]; 
                }
                else{
                    sMax = arr[i];
                }
            }
        }
        System.out.println(sMax);
    }
}