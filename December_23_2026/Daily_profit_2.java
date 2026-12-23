package December_23_2026;
import java.util.*;
public class Daily_profit_2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int arr[]= {-2, 1, -3, 4, -1, 2, 1, -5};
        int maxsum=Integer.MIN_VALUE;
        int currsum=0;
        for(int i=0; i<arr.length; i++){
            currsum+=arr[i];
            maxsum = Math.max(maxsum,currsum);
            if(currsum<0) currsum=0;
        }
        System.out.println("Best Unbroken Streak Total: "+ maxsum);
    }
    
}
