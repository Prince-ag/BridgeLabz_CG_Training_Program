package December_21_2026;
import java.util.*;
public class CombinedAccess_10 {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Permission Code : ");
        int pc = sc.nextInt();
        int view = 1;
        int edit = 2;
        int delete = 4;
        if((pc&view)!=0){
            System.out.println("View: Yes");
        }
        else{
            System.out.println("View: No");
        }
        if((pc&edit)!=0){
            System.out.println("Edit: Yes");
        }
        else{
            System.out.println("Edit: No");
        }
        if((pc&delete)!=0){
            System.out.println("Delete: Yes");
        }
        else{
            System.out.println("Delete: No");
        }
    }
    
}
