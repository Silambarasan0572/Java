import java.util.Scanner;

public class Increment_decrement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an Increment_decrement value : ");
        int value = sc.nextInt();
        value= value++ + ++value * --value - value--;
        System.out.println(value);
    }
}
