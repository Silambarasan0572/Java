import java.util.Scanner;

public class Even_odd {
    public static void main(String[] args) {
        Scanner cs=new Scanner(System.in);
        while (true) {
            System.out.println("if you want to stop press X");
            char stop=cs.next().charAt(0);
            if (stop=='x') {
                break;
            }
            int num=cs.nextInt();
            System.out.print("Find The Even or Odd : ");
            if (num%2==0) {
                System.out.println("Even");
            }
            else{
                System.out.println("Odd");
            }
        }
    }
}
