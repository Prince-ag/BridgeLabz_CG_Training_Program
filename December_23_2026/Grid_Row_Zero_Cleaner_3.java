package December_23_2026;
import java.util.*;
public class Grid_Row_Zero_Cleaner_3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the rows : ");
        int rows = sc.nextInt();
        System.out.print("Enter the no of cols: ");
        int cols = sc.nextInt();
        int arr[][] = new int[rows][cols];
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                arr[i][j]=sc.nextInt();
            }
        }
        boolean row[]= new boolean[rows];
        boolean col[]= new boolean[cols];
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                if(arr[i][j]==0) {
                    row[i]= true;
                    col[j]=true;
                }
            }
        }
        //Update the matrix
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                if(row[i]||col[j]) {
                    arr[i][j]=0;
                }
            }
        }
        //Print the matix 
        System.out.println("The Matrix is : ");
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }

    }
    
}
