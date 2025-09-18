package condition;

import java.util.Scanner;

public class q10 {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.print("Enter the X value : ");
        int x=in.nextInt();
        System.out.println("Enter the Y value : ");
        int y=in.nextInt();
        if (x>0&&y>0) {
            System.out.print("Both are postive numbers :"+x+y);
        }
        else if(x>0&&y<0){
            System.out.println("one is positive and"+y+" another one is negative"+x);
        }
        else if(x<0&&y>0){
             System.out.println("one is negative "+x+"and another one is postive"+y);
        }
        else{
            System.out.println("both are negative numbers "+x+y);
        }
        
    }
}
