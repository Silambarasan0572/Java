package Array;

import java.util.Arrays;

public class Reverse {
    public static void main(String[] args) {
        int[]nums={9,8,7,6,5,4,3,2,1};

        reverse(nums);
        System.out.println(Arrays.toString(nums));

    }
    static void reverse(int[]arr){
                int start=0;
                int end=arr.length-1;
                while (start<=end) {
                    swap(arr, start, end);
                    start++;
                    end--;
                }
    }
    static void swap(int []ans,int index1,int index2){

            int temp=ans[index1];
            ans[index1]=ans[index2];
            ans[index2]=temp;
    }

}
