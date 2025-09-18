import java.util.*;
public class Leapyear {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        while(true){ 
           System.out.print("Find the Leap year :");
           int n=sc.nextInt();
        //    System.out.println(n/4);
           if(n%4==0){
            System.out.println("This year is leap year");
           }
           else{
            System.out.println("This year is not leap year");
           }
        }
    }
}
