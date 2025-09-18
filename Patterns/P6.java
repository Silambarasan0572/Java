package Patterns;

public class P6 {
    public static void main(String[] args) {
        int n=5;
       for(int i=n;i>=0;i--){
            for(int space=n;space>n-i;space--){
                System.out.print(" ");
            }
            for(int j=1;j<=n-i;j++){
                System.out.print("*");
            }
            System.out.println();
       }
    }
}
