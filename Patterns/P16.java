package Patterns;

public class P16 {
    public static void main(String[] args) {
       int n=5;
       for(int i=0;i<n;i++){
        for(int s=0;s<n-i-1;s++){
            System.out.print(" ");
        }
         int num=1;
        for(int j=0;j<=i;j++){
            System.out.print(num+" ");
            //i=4; to start
            //j=0; num=1;
             //4*(4-1)/(1+1)=4*3/2=6;
             //    3     2
            num=num*(i-j)/(j+1);
        }
        System.out.println();
       }
    }
}
