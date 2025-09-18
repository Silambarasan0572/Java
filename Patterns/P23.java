 package Patterns;

public class P23 {

    public static void main(String[] args) {
        int n=4;
        int sp1=4;
        int sp2=6;
        for(int i=0;i<n;i++){
            for(int k=1;k<sp1;k++){
                System.out.print(" ");
            }
            for(int j=1;j<=2*i+1;j++){
                if (j==1||j==2*i+1) {
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            sp1-=1;
            for(int k=0;k<sp2;k++){
                System.out.print(" ");
            }
            for(int j=1;j<=2*i+1;j++){
              
                if (j==1||j==2*i+1) {
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            sp2-=2;
            System.out.println();
        }

    }
}