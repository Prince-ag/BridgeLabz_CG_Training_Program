package December_19_2026;
import java.util.*;
public class Warehouse_8 {
    public static void main(String[] args ){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Coordinates of Zone A (x1, y1) to (x2,y2): ");
        int x1 = sc.nextInt();
        int y1 = sc.nextInt();
        int x2 = sc.nextInt();
        int y2 = sc.nextInt();
        System.out.println("Enter Coordinates of zone B (x3,y3) to (x4,y4): ");
        int x3 = sc.nextInt();
        int y3 = sc.nextInt();
        int x4 = sc.nextInt();
        int y4 = sc.nextInt();
        int width = Math.min(x2,x4) - Math.max(x1,x3);
        int height = Math.min(y2,y4)- Math.max(y1,y3);
        int area = width*height;
        if(area>0){
            System.out.println("Zone Overlap "+ "yes");
        }
        else{
            System.out.println("Zone Overlap" + "no");
        }
        System.out.println("Overlap Area:" + area+ " sq units");
    }
}
