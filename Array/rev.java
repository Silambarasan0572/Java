package Array;

import java.util.Arrays;
import java.util.Scanner;

public class rev {
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        int [] nums=new int[5];
        //intput getting
        for(int i=0;i<nums.length;i++){
            nums[i]=in.nextInt();

        }
      
        int start=nums[0];
        int end=nums.length-1;
        for(int i=start;i<=end;i++){
            sec(nums, start, end);
            start++;
            end--;
        }
          for(int num=start;num<end;num++){
            System.out.println(Arrays.toString(nums));
        }
    }
    static void sec(int[] num,int start,int end){
        int temp=num[start];
        num[start]=num[end];
        num[end]=temp;
    }
}
