package December_19_2026;
import java.util.*;
public class Quadaratic_6 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter values of a and b and c : ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        if(a==0){
            System.out.println("This is not a quadratic equation");
            return;
        }
        int discriminant = b*b - 4*a*c;
        String nature;
        if(discriminant >0){
            nature = "Two real roots";
        }
        else if(discriminant ==0){
            nature = "One repeated real root exists";
        }
        else{
            nature = "No real roots exist";
        }
        System.out.println("Discriminant = " + discriminant);
        System.out.println("Nature of roots:" + nature);
        if(discriminant >0){
            double root1 = (-b + Math.sqrt(discriminant))/(2*a);
            double root2 = (-b - Math.sqrt(discriminant))/(2*a);
            System.out.println("Roots are:" + root1 + " and " + root2);
        }
        else if(discriminant < 0){
            System.out.println("Roots are complex and imaginary");
        }
        else{
            System.out.println("Root is:" + (-b/(2*a)));
        }

    }
}
