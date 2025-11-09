package Lec_2;

public class Rev {
    public static void main(String[] args) {
        int n = 6781;
        int rev = 0;
        while (n>0) {
            int rem = n%10;       //6781 % 10 = 1
            rev = rev*10+rem;
            n=n/10;              //6781 / 10 = 678
        }
        System.out.println(rev);
        
       
    }
}
