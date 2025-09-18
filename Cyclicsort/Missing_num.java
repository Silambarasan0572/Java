package Cyclicsort;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class Missing_num {
    public static void main(String[] args) {
        //         0,1,2,3,4
        int []arr={6,4,5,1,2};
        Ms(arr);
        System.out.println(Arrays.toString(arr));
    }
    static int  Ms(int []arr){
        int i=0;
        while (i<arr.length) {
            int ans=arr[i];
            if (arr[i]<=arr.length && arr[i]!=arr[ans-1]) {
                swap(arr, i, ans-1);

            }
            else{
                i++;
            }


        }
       // System.out.println(Arrays.toString(arr));     
        // just find the index value
        for(int Dx=0;Dx<arr.length;Dx++){
            if (arr[Dx]!=Dx+1) {
               return Dx;
            }
        }
        return arr.length;
    }
    static void swap(int []arr,int f,int s){
        int temp=arr[f];
        arr[f]=arr[s];
        arr[s]=temp;
    }
}
