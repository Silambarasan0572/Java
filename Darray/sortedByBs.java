package Darray;

import java.util.Arrays;

public class sortedByBs {
    public static void main(String[] args) {
        int [][]arr={{10,20,30},
                     {50,60,70},
                     {90,100,110},};
        System.out.println(Arrays.toString(sortedarray(arr, 20)));
    }
    static int[] sortedarray(int [][]arr,int target){
            int r=0;
            int c=arr.length-1;
            while (r< arr.length && c >=0) {
                if (arr[r][c]==target) {
                    return new int[]{r,c};
                }
                if (arr[r][c]<target) {
                    r++;
                }
                else{
                    c--;
                }
            }
            return new int[]{-1,-1};
    }
}
