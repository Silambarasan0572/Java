package Patterns;

public class P22 {
    public static void main(String[] args) {
        int n=5;
        int num=1;
        for(int i=0;i<n;i++){
            for(int j=num;j>=1;j--){
                if (j%2==0) {
                    System.out.print("0"+" ");
                }
                else{
                    System.out.print("1"+" ");
                }
            }
            num++;
            System.out.println();
        }
    }
}
