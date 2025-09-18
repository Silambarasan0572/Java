package condition;

import java.util.Scanner;

public class q2 {
        public static void main(String[] args) {
            Scanner in=new Scanner(System.in);
            System.out.print("Your eligible vote or Not : ");
            int person =in.nextInt();
            if (person>=18) {
                System.out.println("Your eligible for voting");
            }
            else{
                System.out.println("Your not megar");
            }
            // String name=(person>=18)?"Your eligible for voting":"Your not megar";
            // System.out.println(name);

        }
}
