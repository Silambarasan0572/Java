package Array;

import java.util.Arrays;

public class Swapping {
    public static void main(String[] args) {
        int []nums={1,2,4,5,6,3};
       swp(nums,0,5);
    }
    static void swp(int []arr,int index1,int index2){
        int temp =arr[index1];
        arr[index1]=arr[index2];
        arr[index2]=temp;
        System.out.println(Arrays.toString(arr));
       
    }
}
