package condition;

import java.util.Scanner;

public class q3 {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.print("Enter the number is 5 and 11 :");
        int num=in.nextInt();
        if (num%5==0 && num%11==0) {
            System.out.println("it's divisible by 5 and 11");
        }
        else{
            System.out.println("not divisible");
        }

    }
}
