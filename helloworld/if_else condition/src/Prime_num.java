import java.util.Scanner;

public class Prime_num {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = sc.nextInt();
        while (num!=0) {
            if (num % 2 == 0) {
                System.out.println(num + "it's not prime number");
            } else {
                System.out.println(num + "it's prime number");
            }
        }
    }
}
