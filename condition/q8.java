package condition;

import java.util.Scanner;

public class q8 {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.print("ATM Widthdraw Process press 1 \n if you want check balance press 0 : ");
        int check=in.nextInt();
          double amount=100000;
        switch (check) {
            case 0:
              System.out.println("please enter your pin :");
              int pin1=in.nextInt();
              if (pin1==0) {
                 System.out.print("your balance is inseficent balance");
                 break;
              }
              else if (pin1>=999) {
                System.out.print("your account balance is:"+amount);
                break;
              }
            case 1:
            System.out.println("please enter your pin :");
            int pin=in.nextInt();
            if (pin<=999) {
                System.out.print("you need to enter 4 number's");
                break;
            }
            System.out.println("how much money you want widthdraw : ");
             int amount1=in.nextInt();
              int less=499;
            if(amount1>less){
              if(amount1<=10000){
                amount=amount-amount1;
                System.out.println("your widthdraw is successfully");
                System.out.println("your remining amount is "+amount);
                break;
               }
               else{
                System.out.println("your enter maximum amount plz lessthen 10000");
                break;
               }
              } 
            default:
              System.out.print("you can only widthdarw morethen 500!");
                break;
        }
    }
}
