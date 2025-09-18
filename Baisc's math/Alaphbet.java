import java.util.Scanner;

public class Alaphbet {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        System.out.println("find out the type of : ");
        char ch=obj.next().charAt(0);
        if ((ch>='A'&&ch<='Z')||(ch>='a'&&ch<='z')) {
            System.out.print("it's a Alaphate");
        }
        else if (ch>='0'&&ch<='9') {
            System.out.println("it's a Number");
        }
        else{
            System.out.println("Not Define");
        }
    }
}
