package condition.Patterns;

public class P2 {
    public static void main(String[] args) {
        for(int i=1;i<5;i++){
            for(int s=5;s>=i;s--){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
             //   System.out.print(j+" ");
               if (j==1||j==i||i==4) {
                System.out.print("*"+" ");
               }
               else{
                System.out.print(" "+" ");
               }
            }
            System.out.println();
        }
    }
}
