package December_22_2026;
import java.util.*;
public class Grid90DegreeClockwise_2 {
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
        int[][]result = new int[cols][rows];
        for(int i=0; i<rows; i++){
            for(int j=0; j<cols; j++){
                result[j][rows-1-i]= arr[i][j];
            }
        }
        for(int i=0; i<result.length; i++){
            for(int j=0; j<result[0].length; j++){
                System.out.print(" "+result[i][j]);
            }
            System.out.println();
        }

    }
    
}
