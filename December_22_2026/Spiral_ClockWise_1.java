package December_22_2026;
import java.util.*;
public class Spiral_ClockWise_1 {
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
        int sr=0;
        int er= rows-1;
        int stc=0;
        int enc=cols-1;
        while(sr<=er && stc<=enc){
            //Print top row
            for(int i=stc; i<=enc; i++){
                System.out.print(" "+ arr[sr][i]);
            }
            //print end col
            for(int j=sr+1; j<=er; j++){
                System.out.print(" "+ arr[j][enc]);
            }
            //print end row
            if(sr<er){
            for(int k=enc-1; k>=stc; k--){
                System.out.print(" "+ arr[er][k]);
            }}
            //print start col
            if(stc<enc){
            for(int l=er-1; l>=sr+1; l--){
                System.out.print(" "+arr[l][stc]);
            }}
            sr++;
            er--;
            stc++;
            enc--;
        }

    }
    
}
