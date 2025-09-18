package condition.Patterns;

public class P11 {
    public static void main(String[] args) {
        int n=5;
        for(int i=2;i<n;i++){
            for(int j=1;j<=i;j++){
                // System.out.print(j);
                if (j==1||j==i-1||i==4) {
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            for(int s=1;s<n-i;s++){
                System.out.print("  ");
            }
             for(int j=1;j<=i;j++){
                // System.out.print(j);
               if (j==1||j==i-1||i==4) {
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        int sp=3;
        for(int i=1;i<n;i++){
            for(int j=1;j<n-i-1;j++){
               // System.out.print(j);
                 if (j==1||j==n-i-2) {
                    System.out.print("*");
                }
                 else{
                    System.out.print(" ");
                }
            }
            
            for(int s=0;s<sp;s++){
                System.out.print(" ");
            }
            for(int j=1;j<n-i-1;j++){
               // System.out.print(j);
                 if (j==1||j==n-i-2) {
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            sp=sp+2;
            System.out.println();
        }
    }
}
