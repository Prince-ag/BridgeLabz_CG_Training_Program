package December_21_2026;
import java.util.*;
public class UniversityEndingScore_11 {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the 3 Subject Marks : ");
    int a = sc.nextInt();
    int b = sc.nextInt();
    int c = sc.nextInt();
    int total = a+b+c;
    float percentage = total/3.0f;
    float pointScore = percentage/10.0f;
    System.out.println("Percentage : " + percentage + "%");
    System.out.println("Point Score : " + pointScore);
    if(pointScore>8.5 && a>=50 && b>=50 && c>=50){
        System.out.println("Standing : First Division with Distinction ");
    }
    else if(pointScore >= 6.0){
        System.out.println("Standing : First Division");
    }
    else if(pointScore >= 4.0){
        System.out.println("Standing : Pass");
    }
    else if (pointScore <4.0 || a<40 || b<40 || c<40){
        System.out.println("Standing : Fail");
    }
} 
}
