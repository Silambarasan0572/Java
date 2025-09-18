package condition;

import java.util.Scanner;

public class q5 {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the A B C angle's :");
        int threeangle=0;
        for(int i=0;i<3;i++){
            int num =in.nextInt();
            threeangle+=num;

        }
        if (threeangle==180) {
            System.out.println("valid angle");
        }
        else{
            System.out.println("Not vaild angle");
        }
    }
}
