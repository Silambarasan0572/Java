package Cyclicsort;

import java.util.Arrays;

public class dome {
    public static void main(String[] args) {
        int[] arr={4,3,2,5,1};
        sort(arr);
        System.out.println(Arrays.toString(arr));
        
    }
    static void sort(int []arr){
        int i=0;
        while (i<arr.length) {
///             3        i=3
            int find =arr[i]-1;
             //   i=0
            if (arr[i]!=arr[find]) {
                ///       f    s
                swap(arr, i, find);
            }
            else{
                i++;
            }
        }
    }
    static void swap(int []arr,int f,int s){
            int temp=arr[f];
            arr[f]=arr[s];
            arr[s]=temp;
    }
}
