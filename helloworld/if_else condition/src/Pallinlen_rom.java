import java.util.Scanner;

public class Pallinlen_rom {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of pallinlen :");
        String pallinlen = sc.nextLine();
        int length = pallinlen.length();
//        System.out.println("The length of pallinlen is : "+length);
        int num=length;
         String reverse="";
        for (int i = 0;i <=length;i++) {
            reverse+=pallinlen.charAt(i);

            }
        System.out.println(reverse);


    }
}
