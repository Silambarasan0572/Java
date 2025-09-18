package condition.Patterns;

public class P4 {
    public static void main(String[] args) {
        int n=5;
        for(int i=1;i<=n;i++){
            for(int s=0;s<n-i;s++){
                System.out.print(" ");
            }
           for(int j=i;j>0;j--){
            System.out.print(j);
           }
           for(int h=2;h<=i;h++){
            System.out.print(h);
           }
            System.out.println();
        }
    }
}
