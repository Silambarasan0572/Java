package helloworld;

import java.util.Scanner;

public class For_num_add {
   public static void main(String[] args) {
    Scanner cs=new Scanner(System.in);
    System.out.print("Enter your number :");
    int n=cs.nextInt();
    int sum=0;
    for(int i=1;i<=n;i++){
        sum=sum+i;
    }
    System.out.println(sum);
   } 
}
