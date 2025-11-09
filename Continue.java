package Lec_2;

public class Continue {
    public static void main(String[] args) {
        for(int i =1; i<=5 ; i++){
            if(i==3){
                continue;     // continue particular intration se skip kar deta hai and then i lo increase kar deta hai 
            }
            System.out.println(i);
        }
    }
}
