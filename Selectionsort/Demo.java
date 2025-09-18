package Selectionsort;

import java.util.Arrays;

public class Demo {
    public static void main(String[] args) {
        int []arr={4,5,6,3,2,1};
        selection(arr);
        System.out.print(Arrays.toString(arr));

    }
    static void selection(int[] arr){
        for(int i=0;i<arr.length;i++){
            int last=arr.length-i-1;
            int maxget=Max(arr, 0, last);
            swap(arr,maxget,last);
        }

    }
    static void swap(int []arr,int frist,int second){
        int temp=arr[frist];
        arr[frist]=arr[second];
        arr[second]=temp;
    }
    static int Max(int []arr,int start,int end){
        int max=start;
        for(int i=start;i<=end;i++){
           if (arr[max]<arr[i]) {
                max=i;
           }
            
        }
        return max;
    }
}
