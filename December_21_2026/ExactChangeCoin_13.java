package December_21_2026;
import java.util.*;
public class ExactChangeCoin_13 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Paid Money And Ticket fair : ");
        int paid = sc.nextInt();
        int fair = sc.nextInt();
        int charge = paid-fair;
        int notes[] = {500,200,100,50,10,5,2,1};
        for(int note : notes){
            int count = charge/note;
            charge = charge%note;
            if(count>0){
                System.out.print(note + "x" + count);
            }
            if(charge>0){
                System.out.print(" | ");
            }
        }
    }
    
}
