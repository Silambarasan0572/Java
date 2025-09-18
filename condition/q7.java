package condition;

import java.util.Scanner;

public class q7 {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.print("find the how many units used :");
        int num=in.nextInt();
        if (num<=100) {
            System.out.println("eletrical bill is free");
        }
        else if (num>=200) {
            System.out.println("eletrical bill is 10 rupees");
        }
        else if (num>=500) {
            System.out.println("eletrical bill is 100 rupees");
        }
        else{
            System.out.println("eletrical bill is 500");
        }
    }
}
