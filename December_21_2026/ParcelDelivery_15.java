package December_21_2026;
import java.util.*;
public class ParcelDelivery_15 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Fragile : (YES/NO) : ");
        String fragile = sc.nextLine();

        System.out.print("Enter Perishable : (YES/NO) : ");
        String perishable = sc.nextLine();
        
        System.out.print("Enter Express : (Yes/No) : ");
        String express = sc.nextLine();

        System.out.print("Enter the Distance in km : ");
        int distance = sc.nextInt();

        int priorityScore =0;
        if(fragile.equals("YES")){
            priorityScore+=40;
        }
        if(perishable.equals("YES")){
            priorityScore+=50;
        }
        if(express.equals("YES")){
            priorityScore+=30;
        }
        if(distance > 200){
            priorityScore+=20;
        }
        System.out.println("Priority Score : " + priorityScore);
        if(priorityScore>=80){
            System.out.println("Tier : 'Tier-1 Urgent' ");
        }
        else if(priorityScore>=40 && priorityScore<=79){
            System.out.println("Tier : 'Tier-2 fast' ");
        }
        else{
            System.out.println("Tier : 'Tier-3 Standard' ");
        }
        
    }
    
}
