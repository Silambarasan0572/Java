package Binear_Search;

import java.util.Arrays;

public class Occurence {
    public static void main(String[] args) {
        //index   {0,1,2,3,4,5,6, 7, 8};
        int []arr={5,8,8,8,8,8,10,10,10};
        int targat=8;
        int t=Bsearch(arr, targat, true);
        int f=Bsearch(arr, targat, false);
        System.out.println((t+" "+f));

    }
    static int Bsearch(int arr[],int target,boolean find){
        int start=0;
        int end=arr.length-1;
        while (start<end) {
            int mid=start+(end-start)/2;
            if (target<arr[mid]) {
                end=mid-1;
            }
           else if (target>arr[mid]) {
                start=mid+1;
            }
            else{
                if (find) {
                    end=mid-1;
                }
                else{
                    start=mid+1;
                }
            }
        }
       
        return (find)?start+1:start;
    }
}
