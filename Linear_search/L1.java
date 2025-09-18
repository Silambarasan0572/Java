package Linear_search;

import java.util.Arrays;

public class L1 {
    public static void main(String[] args) {
        int [] nums={2,3,4,5,6,7,8,9,10};
        int target=10;
        // find_in(nums, target);
    //    System.out.println(value(nums, target));
       String name="Simbu";
       char index='m';
    //    System.out.println(alaphbetIndex(name, index));
    // System.out.println(Arrays.toString(name.toCharArray()));

        // int result=RangeIndex(nums,target,1,8);
        // System.out.println(result);
        int min=Min0farray(nums, target);
        System.out.println(min);
    }
    static void find_in(int []arr, int target){

        if (arr.length==0) {
            System.out.println("it's a nagative number");
        }
        for(int i=0;i<arr.length;i++){
            int ans=arr[i];
            if (ans==target) {
                System.out.println("your index number is :"+i);
            }
        }
    } 

    static boolean value(int []arr,int target){
        if (arr.length==0) {
            return false;
        }
        for(int i=0;i<arr.length;i++){
            int ans=arr[i];
            if (ans==target) {
                return true;
            }
        }
        return false;
    }

    static boolean alaphbet(String str,char target){
            if (str.length()==0) {
                return false;
            }
            for(int i=0;i<str.length();i++){
                if (str.charAt(i)==target) {
                    return true;
                }
            }
            return false;
    }
    
    static int alaphbetIndex(String str,char target){

        if (str.length()==0) {
            return -1;
        }
        for(int i=0;i<str.length();i++){
            if (str.charAt(i)==target) {
                return i;
            }

        }
        return -1;
    }

    static boolean inside(String str, char target){
            if (str.length()==0) {
                return false;
            }
           for(char ans:str.toCharArray()){
                if (ans==target) {
                    return true;
                }
           }
           return false;
    }

    static int RangeIndex(int[]arr,int target,int start,int end){
        if (arr.length==0) {
            return -1;
        }
        for(int i=start;i<=end;i++){
            int ans=arr[i];
            if (ans==target) {
                return i;
            }
        }
        return -1;
    }

    static int Min0farray(int []arr,int target){
        int min=arr[0];
        for(int i=1;i<arr.length;i++){
            if (arr[i]<min) {
                min=arr[i];
            }
        }
        return min;
    }

    
}

