package Array;

import java.util.Arrays;
import java.util.Scanner;

public class Largestnum {
    static{
        System.out.println("Enter the array number :");
    }
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
       int[]nums=new int[3];
       
        for(int i=0;i<nums.length;i++){
            nums[i]=in.nextInt();
        }
         int max=nums[0];
        for (int i=1;i<nums.length;i++) {
            if (max<nums[i]) {
                max=nums[i];
            }
            
        }
         System.out.println("your highest number :"+max);
        
    }
}
