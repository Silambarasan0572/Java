package Patterns;

public class P18 {
    public static void main(String[] args) {
        int n=5;
        int s=0;
      for(int i=0;i<n;i++){
        for(int j=0;j<n-i;j++){
            System.out.print("*");
        }
        for(int k=0;k<s;k++){
            System.out.print(" ");
        }
        for(int j=n;j>i;j--){
            System.out.print("*");
        }
        s+=2;
        System.out.println();
      }
      s=8;
      for(int i=0;i<n;i++){
      for(int j=0;j<=i;j++){
        System.out.print("*");
      }
      for(int k=0;k<s;k++){
        System.out.print(" ");
      }
      for(int j=0;j<=i;j++){
        System.out.print("*");
      }
      s-=2;
      System.out.println();
    }
    }
}
