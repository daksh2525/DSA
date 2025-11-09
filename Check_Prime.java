package Lec_2;
import java.util.*;

public class Check_Prime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int fact = 0; 
        for(int i = 2; i<n; i++ ){
            if(n%i==0){
                fact++;
                break;
            }
        }
        if(fact>=1){
            System.out.println("It is not a Prime Number");
        }
        else{
            System.out.println("It is a Prime Number");
        }
        sc.close();
    }
}
