package helloworld.src;

import java.util.Scanner;

public class Prime_num {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Find the prime number");
        int n=sc.nextInt();
        for(int i=2;i<=n/2;i++){
            if (n%i==0) {
                System.out.println("it's prime number");  
                break;
            }
            else{
                System.out.println("it's not prime number");
            }
           
        }

    }
}
