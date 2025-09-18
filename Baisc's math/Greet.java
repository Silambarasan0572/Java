import java.util.Scanner;

public class Greet {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        String  name="simbu";
        System.out.println(name);
         message(name);

    }
    static void message(String parson){
        parson="Hello";
        System.out.println(parson);
    }
}
