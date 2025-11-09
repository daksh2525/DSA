package Lec_2;
import java.util.*;

public class Rhombus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row = 1;
        int n = sc.nextInt();
        int star = 1;
        int space = n-1;
        while (row<=2*n-1) {
            int i = 1;
            while (i<=space) {
                System.out.print("  ");
                i++;
            }
            int j = 1;
            while (j<=star) {
               
                   System.out.print("* ");
               
               
               j++;
               
            }
            if(row<n){
               star+=2;
               space--; 
            }
            else{
                 star-=2;
                 space++;
            }
            // next line prev
           
            row++;
            System.out.println("");
        }
        sc.close();
    }
}
