package December_23_2026;
import java.util.*;
public class Stock_Price_4 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int [] arr = {70, 15, 50, 30, 65, 40};
        int maxPro = Integer.MIN_VALUE;
        int pro =0;
        int min = arr[0];
        for(int i=1; i<arr.length; i++){
            if(arr[i]<min) min = arr[i];
            pro = arr[i]-min;
            maxPro = Math.max(maxPro,pro);
        }
        System.out.println("Best Trade Profit: Rs "+ maxPro);
    }
    
}
