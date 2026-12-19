package December_18_2026;
import java.util.Scanner;
public class NextDayCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Day:");
        int day = sc.nextInt();
        System.out.println("Enter Month:");
        int month = sc.nextInt();
        System.out.println("Enter Year:");
        int year = sc.nextInt();
        int daysInMonth;

        if(month == 2){
            if(year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)){
                daysInMonth = 29;
            }else{
                daysInMonth = 28;
            }
        }
        else if(month == 4 || month == 6 || month == 9 || month == 11){
            daysInMonth = 30;
        }
        else{
            daysInMonth = 31;
        }
        if(day < daysInMonth){
            day++;
        }else{
            day = 1;
            if (month == 12) {
                month = 1;
                year++;
            } else {
                month++;
            }
        }
        System.out.println("Next Date: " + String.format("%02d-%02d-%04d", day, month, year));
        sc.close();
    }
}
