package helloworld.src;

import java.util.Scanner;

public class Largest_num {
    public static void main(String[] args) {
        Scanner cs=new Scanner(System.in);
       while (true) {
        System.out.print("IF you want to stop this "+x);
        char x='x'; 
        break;
        System.out.print("Enter first number :");
        int num1=cs.nextInt();
        System.out.print("Enter second number :");
        int num2=cs.nextInt();
        if (num1>num2) {
            System.out.println(num2);
        }
        else{
            System.out.println(num1);
        }
        
       }
      
 
    }
}
