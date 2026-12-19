package December_19_2026;
import java.util.*;
public class ThreeFactorLoan {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Credit Score, Annual Income, Debt Ratio: ");
        int credit_score = sc.nextInt();
        int Annual_income = sc.nextInt();
        int Debt= sc.nextInt();
        if(credit_score <600){
            System.out.println("Your loan is rejected due to low credit score.");
            
        }
        else if(credit_score >=600 && credit_score <=749 && Annual_income >= 400000 && Debt <=35){
            System.out.println("Your loan is approved with interest rate of 11.5% standard.");
        }
        else if(credit_score >=750 && Debt <=40){
            System.out.println("Your loan is approved with interest rate of 9% Prime.");
        }
        else{
            System.out.println("your loan is Manual review required.");
        }
    }
    
}
