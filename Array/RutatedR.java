package Array;

import java.util.Arrays;

public class RutatedR {
    public static void main(String[] args) {
        int []nums={1,2,3,4,5,6,7};
        int k=3;
        int n=nums.length;
        k=k%n;
        int[]temp=new int[k];
        //copy the k element value's
        for(int i=0;i<k;i++){
            temp[i]=nums[i];//[1,2,3];
        }
        //shfit
        for(int i=k;i<n;i++){
            nums[i-k]=nums[i];//[4,5,6,7_,_,_]
        }
        //rotute
        int j=0;
        for(int i=n-k;i<n;i++){
            nums[i]=temp[j];
            j++;
        }
        System.out.println(Arrays.toString(nums));

    }
}
