package Patterns;

public class P24 {

  public static void main(String[] args) {
    int n=5;
    int sp=2*n-1;
    //top half
    for(int i=0;i<n;i++){
      for(int j=0;j<=i;j++){
        // System.out.print(j);
        if (j==0||j==i) {
          System.out.print("*");
        }
        else{
          System.out.print(" ");
        }
      }
      for(int k=0;k<sp;k++){
        System.out.print(" ");
      }
      for(int j=0;j<=i;j++){
        // System.out.print(j);
         if (j==0||j==i) {
          System.out.print("*");
        }
        else{
          System.out.print(" ");
        }
      }
      sp-=2;
      System.out.println();
     
    }
     sp=1;
     //bottom half
      for(int i=n-1;i>=0;i--){
        for(int j=0;j<=i;j++){
          // System.out.print(j);
           if (j==0||j==i) {
          System.out.print("*");
        }
        else{
          System.out.print(" ");
        }
        }
        for(int k=0;k<sp;k++){
          System.out.print(" ");
        }
        for(int j=0;j<=i;j++){
         // System.out.print(j);
             if (j==0||j==i) {
          System.out.print("*");
        }
        else{
          System.out.print(" ");
        }
        }
        sp+=2;
        System.out.println();
      }
  }
}