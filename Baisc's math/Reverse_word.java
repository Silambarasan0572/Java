import java.util.Scanner;

public class Reverse_word {
    public static void main(String[] args) {
       Scanner obj=new Scanner(System.in);
       System.out.println("Enter the name :");
       String name=obj.nextLine();
       String reverse="";
       int namelenght=name.length()-1;
       for(int i=namelenght;i>=0;i--){
            reverse+=name.charAt(i);
       }
       System.out.println("your reverse string is :"+reverse);
       

    }
}
