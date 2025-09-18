import java.util.Scanner;

public class Precedence_operator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer A: ");
        int a = sc.nextInt();
        System.out.print("Enter an integer B: ");
        int b = sc.nextInt();
        int c=(a*b-10)/10;
        System.out.println(c);
    }
}
