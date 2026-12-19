package December_19_2026;
import java.util.*;
public class HotelRoom_7 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Room Type (S/D/U):");
        String roomtype = sc.next();
        System.out.print("Enter Number of Nights:");
        int nights = sc.nextInt();
        System.out.print("Peak Season (yes/no):");
        String peak = sc.next();
        System.out.print("Enter Weekend (yes/no):");
        String weekend = sc.next();
        System.out.print("Enter Breakfast (yes/no):");
        String breakfast = sc.next();
        double nightrate =0;
        if(roomtype.equals("S")){
            nightrate +=2500;
        }
        else if(roomtype.equals("D")){
            nightrate +=4000;
        }
        else{
            nightrate += 7000;
        }
        if(peak.equals("yes")){
            nightrate += nightrate*0.25;
        }
        if(weekend.equals("yes")){
            nightrate += 500;
        }
        if(breakfast.equals("yes")){
            nightrate += 350;
        }
        System.out.println("Nightly cost is : " + nightrate);
        System.out.println("Total cost for " + nights + " nights is : " + nightrate*nights);
    }

}
