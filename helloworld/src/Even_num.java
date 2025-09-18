package helloworld.src;

import java.util.Scanner;

public class Even_num {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in );
        System.out.print("Find the even number :");
        int num=sc.nextInt();
        int sum=0;
        for(int i=1;i<=num;i++){
            sum=sum+i;
            if (i%2==0) {
                System.out.println("it's a even");
                break;
            }
            else{
                System.out.println("it's a odd");
                break;
            }
           
        }
        System.out.println(sum);
    }
    
}
