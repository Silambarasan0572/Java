import java.util.*;
public class Pattern_contiune {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      System.out.print("enter your message : ");
      int num=sc.nextInt();
      for(int  i=1;i<=num;i++){
        System.out.println("hi");
        if(i==5){
            System.out.println("STR");
            continue;
        }
        System.out.println("hello");
      }  
      System.out.println("finished");
    }
}
