package Binear_Search;

import java.util.Arrays;

public class Ceiling_BS {
    public static void main(String[] args) {
        int[]arr={2,3,5,9,14,16,18};
        int target=5;
        int ans=ceiling(arr, target);
        System.out.println("Your ceiling answer :"+(ans));

    }
    // return the index=no is greater then >= target;
    static int ceiling(int []arr,int target){
            if (arr.length==0) {
                return -1;
            }
                int start=0;
                int end=arr.length-1;
                boolean IsASc=arr[start]<arr[end];
                while (start<=end) {
                    int mid=start+(end-start)/2;
                    if (target==arr[mid]) {
                        return mid;
                    }
                    if (IsASc) {
                        if (target<arr[mid]) {
                            end=mid-1;

                        }
                        else{
                            start=mid+1;
                        }
                    }
                    else{
                        if (target>arr[mid]) {
                            end=mid-1;

                        }
                        else{
                            start=mid+1;
                        }
                    }
                    
                }
            return start;
    }
}
