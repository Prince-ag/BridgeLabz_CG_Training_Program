package December_21_2026;
import java.util.*;
public class WaterSupply_12 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Usages in KL: ");
        int Usage = sc.nextInt();
        int charge = 0;
        if(Usage>0 && Usage<=20){
            charge = Usage*15;
        }
        else if(Usage>20 && Usage<=50){
            charge = 20*15 + (Usage-20)*28;
        }
        else if(Usage>50){
            charge = 20*15 + 30*28 + (Usage-50)*42;
        }
        

        float levi=0.0f;
        if(Usage>60){
            levi = charge*0.12f;
        }
        if(Usage<15){
            charge = charge-100;
        }
        System.out.println("Usage Charge: Rs" + charge);
        if(levi>0){
            System.out.println("Levy Charge: Rs" + levi);
        }
        System.out.println("Total Charge : Rs" + (charge+levi));
    }
}
