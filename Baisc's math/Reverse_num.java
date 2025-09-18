import java.util.*;
import java.util.Scanner;
public class Reverse_num {
    public static void main(String[] args) {
        Scanner cs=new Scanner(System.in);
      System.out.print("Enter the Reverse number : ");
        String name=cs.nextLine();
        String name2=name;
        StringBuffer sb=new StringBuffer(String.valueOf(name));
        StringBuffer rev1=sb.reverse();
        System.out.println(rev1);
        if(name2.contentEquals(sb)) {
          System.out.println("it's a Pallindrome");
        }
        else{
          System.out.println("it's not Pallindrome");
        }


    }
}
