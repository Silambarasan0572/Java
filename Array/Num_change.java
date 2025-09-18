package Array;

import java.util.Arrays;
import java.util.Scanner;

public class Num_change {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int []arr=new int[5];
        for(int i=0;i<arr.length;i++){
            arr[i]=obj.nextInt();
        }
        sum(arr);
        System.out.print(Arrays.toString(arr));
    }
    static void sum(int[]num){
            num[2]=33;
    }
}
