package Array;

import java.util.Arrays;
import java.util.Scanner;

public class Demo {
    public static void main(String[] args) {
        Scanner obj=new Scanner(System.in);
        int []arr=new int [5];
        for(int i=0;i<arr.length;i++){
            arr[i]=obj.nextInt();
        }
        // for(int num: arr){
        //     System.out.print(num+" ");
        // }
        System.out.print(Arrays.toString(arr));
    }
}
