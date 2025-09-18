package Patterns;

public class P25 {
    public static void main(String[] args) {
        int n=4;
        for(int i=0;i<=n;i++){
            for(int k=0;k<=n-i-1;k++){
                System.out.print(" ");
            }
            for(int j=0;j<=n;j++){
                if (j==0||i==0||j==4||i==4) {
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
