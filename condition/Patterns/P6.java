package condition.Patterns;

public class P6 {
    public static void main(String[] args) {
        int n=5;
        for(int i=1;i<n;i++){
            for(int s=0;s<=i;s++){
                System.out.print(" ");
            }
            for(int j=1;j<(2*n)-(2*i);j++){
                System.out.print(j);
            }
            System.out.println();
        }
        for(int i=2;i<n;i++){
            for(int s=0;s<n-i+1;s++){
                System.out.print(" ");
            }
            for(int j=1;j<=(2*i)-1;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
