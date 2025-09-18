import jdk.dynalink.beans.StaticClass;

import java.util.Scanner;

public class Shifting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an Left Shift value: ");
        int x = sc.nextInt();
        System.out.println(x<<1);
        System.out.println("Enter an Right Shift value: ");
        int y = sc.nextInt();
        System.out.println(y>>1);


    }

}
