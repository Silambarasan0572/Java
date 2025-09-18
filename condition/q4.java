package condition;

import java.util.Scanner;

public class q4 {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("find the whethere it's A D S :");
        char ch=in.next().charAt(0);
        if (ch>='a'&& ch<='z'||ch>='A'&& ch<='z' ) {
            System.out.println("it's a alpahbit");
        }
        else if (ch>='0' && ch<='9') {
            System.out.println("it's a number");
        }
        else if (ch>='!' && ch<='{') {
            System.out.print(" it's a spcial charater");
        }
    }
}
