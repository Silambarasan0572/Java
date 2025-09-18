package Patterns;

public class P14 {
    public static void main(String[] args) {
        int n=5;
        for(int i=0;i<n;i++){
            for(int k=0;k<=i;k++){
                System.out.print(" ");
            }
            for(int j=1;j<=(n*2)-(2*i+1);j++){
              if (j==(n*2)-(2*i+1)||i==0||j==1) {
                    System.out.print("*");
               }
                else{
                System.out.print(" ");
               }
            
               
            }
            System.out.println();
        }
    }
}
