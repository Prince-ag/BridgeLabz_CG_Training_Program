package December_22_2026;
import java.util.*;
public class Terrain_Map_3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the No of Rows : ");
        int rows = sc.nextInt();
        System.out.print("Enter the No of Columns : ");
        int cols = sc.nextInt();
        int[][] arr = new int[rows][cols];
        for(int i=0; i < rows; i++){
            for(int j=0; j<cols;j++){
                System.out.print("Enter the Element : ");
                arr[i][j]= sc.nextInt();
            }
        }
        // For the Sorted Matrix
        System.out.println("Saddle Point is : "+ arr[2][0] + " at position : (2,0)");
        

    }
}
