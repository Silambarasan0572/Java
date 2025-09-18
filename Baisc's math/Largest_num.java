import java.util.Scanner;

public class Largest_num {
    public static void main(String[] args) {
        Scanner cs=new Scanner(System.in);
        while (true) {
            System.out.print("Enter you the first number : ");
            int first=cs.nextInt();
            System.out.print("Enter you the second number : ");
            int second=cs.nextInt();
            int max=(first>second)?first:second;
            System.out.println(max);

        }
    }
}
