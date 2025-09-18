package Patterns;

public class P31 {
    public static void main(String[] args) {
       int n=4;
      int size=2*n-1;
      for(int i=0;i<size;i++){
        for(int j=0;j<size;j++){
            int top=i;
            int left=j;
            int right=size-1-j;
            int buttom=size-1-i;
            int ans=Math.min((Math.min(top, buttom)),(Math.min(right,left)));
            System.out.print(n-ans+" ");
        }
        System.out.println();
      }

       
    }
}

