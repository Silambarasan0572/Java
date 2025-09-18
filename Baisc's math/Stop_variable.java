import java.util.Scanner;

public class Stop_variable {
    public static void main(String[] args) {
        Scanner cs=new Scanner(System.in);
        while (true) {
            System.out.println("if you want ot stop press X :");
            char user=cs.next().charAt(0);
            if (user=='x') {
             break;
            }
            System.out.print("Enter num 1 :");
            int num1=cs.nextInt();
            System.out.print("Enter num 2 :");
            int num2=cs.nextInt();
            int num3=num1+num2;
            System.out.println("Your value is :"+num3);
        }
    }
}
