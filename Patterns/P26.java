package Patterns;

public class P26 {
    public static void main(String[] args) {
        int n=7;
        for(int i=1;i<=n;i++){
            for(int j=n-i-1;j>=0;j--){
              System.out.print(" "+i);
            }
            System.out.println();
        }
    }
}
