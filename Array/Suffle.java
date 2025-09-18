package Array;

import java.util.Arrays;

public class Suffle {
    public static void main(String[] args) {
        int []nums={2,5,1,3,4,7};
        int n=3;
        
       find(nums, n);

    }
    static void find(int []arr,int n){
       int[] result=new int[2*n];
        for(int i=0;i<n;i++){
            result[2*i]=arr[i];
            result[2*i+1]=arr[n+i];
        }
       System.out.println(Arrays.toString(result));
        }
    }

