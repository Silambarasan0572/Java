package src;

import java.util.Scanner;

/**
 * Pattern
 */
public class Pattern {

    public static void main(String[] args) {
        Scanner cs=new Scanner(System.in);
        System.out.print("Enter you how many rows needed :");
        int num=cs.nextInt();
        for(int i=1;i<=num;i++){
            for(int j=i;j<=num;j++){
                System.out.print(" *");
            }
            System.out.println("");
        }
    }
}
