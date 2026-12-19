package December_18_2026;
import java.util.Scanner;
public class taxCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Annual Income: ");
        double income = sc.nextDouble();
        double tax = 0;
        if(income > 1200000){
            tax = tax + (income - 1200000) * 0.15;
            tax = tax + 500000 * 0.10;
            tax = tax + 400000 * 0.05;
        }
        else if(income > 700000){
            tax = tax + (income - 700000) * 0.10;
            tax = tax + 400000 * 0.05;
        }
        else if(income > 300000){
            tax = tax + (income - 300000) * 0.05;
        }

        double cess = tax * 0.04;
        double totalTax = tax + cess;
        double netIncome = income - totalTax;

        System.out.println("Base Tax       : Rs " + tax);
        System.out.println("Cess (4%)      : Rs " + cess);
        System.out.println("Total Tax      : Rs " + totalTax);
        System.out.println("Net Take-Home  : Rs " + netIncome);

        sc.close();
    }
}
