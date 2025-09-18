import java.util.Scanner;

public class Type_Casting {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a value 1: ");
        int a=sc.nextInt();
        System.out.println("Enter a value 2: ");
        int b=sc.nextInt();
        a=b+a;
        b=a-b;
        a=a-b;
        System.out.println("Enter a value 3: "+a);

    }
}
