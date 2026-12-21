package December_21_2026;
import java.util.*;
public class TrainArrival_14 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Departure Time (HH:MM) : ");
        String departureTime = sc.nextLine();
        System.out.print("Enter Travel Duration  in Minutes: ");
        int travelDuration = sc.nextInt();
        int totalMinutes = Integer.parseInt(departureTime.split(":")[0])*60 + Integer.parseInt(departureTime.split(":")[1]) + travelDuration;
        int days = totalMinutes/1440;
        int remainingMinutes = totalMinutes%1440;
        int remaiingHour = remainingMinutes/60;
        int remaiingMinute = remainingMinutes%60;
        System.out.println("Arrival Time : " + String.format("%02d:%02d", remaiingHour, remaiingMinute));
        System.out.println("Days Taken : " + days);
        


    }
    
}
