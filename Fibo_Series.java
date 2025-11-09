package Lec_2;

public class Fibo_Series{
    public static void main(String[] args) {
          int n = 6 ;
          int a = 0;
          int b = 1;
          for(int i = 1; i<=n+1; i++){
            System.out.println(a);
             int sum = a + b;
             a = b;
             b = sum;
            
          }
         
    }
}
