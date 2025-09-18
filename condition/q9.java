package condition;

import java.util.Scanner;

public class q9 {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("find the number is vaild or not between 1 to 100 : ");
        int num=in.nextInt();
        if (num>100 && num<0) {
            System.out.println("Not vaild !!!");
        }
        else{
            System.out.println("Number is vaild.");
        }
    }
}
