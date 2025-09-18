package Patterns;

public class P17 {
    public static void main(String[] args) {
        int n=5;
        //Upper case
        for(int i=0;i<n;i++){
            for(int k=0;k<=n-i;k++){
                System.out.print(" ");
            }
            for(int j=i;j>0;j--){
                System.out.print(j);
            }
            for(int j=2;j<=i;j++){
                System.out.print(j);
        }
            System.out.println();
        }
        //lower case
        int add=3;
        n=4;
        for(int i=n-1;i>=1;i--){
            for(int k=1;k<=add;k++){
                System.out.print(" ");
            }
           for(int j=i;j>=1;j--){
            System.out.print(j);
           }
           for(int j=2;j<=i;j++){
            System.out.print(j);
           }
           add+=1;
       System.out.println();
        
    }
    }
}
