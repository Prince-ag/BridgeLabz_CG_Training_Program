package December_19_2026;
import java.util.*;

public class StartThermostat_9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter The Season (S/W) : ");
        String season = sc.next().toUpperCase();
        System.out.print("Enter the Room Temperature : ");
        int temp = sc.nextInt();
        String mode;
        if(season.equals("S")){
            if(temp>28){
                mode = "High Cool";
            }else if(temp >= 23){
                mode = "Eco Cool";
            }else{
                mode = "Fan Only";
            }
            System.out.println("Season:Summer|Temp: " + temp + " C -> Mode: " + mode);
        }
        else if(season.equals("W")){
            if (temp < 16) {
                mode = "High Heat";
            }else if(temp <= 22){
                mode = "Eco Heat";
            }else{
                mode = "Fan Only";
            }
            System.out.println("Season:Winter|Temp: " + temp + " C -> Mode: " + mode);
        }else{
            System.out.println("Invalid Season!");
        }
        sc.close();
    }
}