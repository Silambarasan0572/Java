package Binear_Search;

public class FindpivotDoplucate {
    public static void main(String[] args) {
        //          0,1,2,3,4,5
        int []nums={2,2,2,2,2,9};
        System.out.println(findPivotDp(nums));

    }
    static int findans(int []arr,int targat){
        int pivot=findPivotDp(arr);
        if (pivot==-1) {
            return Find_BS(arr, targat,0,arr.length-1);
        }
        //case 1
        if (pivot==targat) {
            return pivot;
        }
        //case 2
        if (targat>=arr[0]) {
            return Find_BS(arr, targat, 0, pivot-1);
        }
        return Find_BS(arr, targat, pivot+1, arr.length-1);
    }
     static int Find_BS(int []arr,int target,int start,int end){
        while (start<=end) {
            int mid=start+(start+end)/2;
            if (target<arr[mid]) {
                end=mid-1;

            }
            else if (target>arr[mid]) {
                start=mid+1;
            }
            else{
                return mid;
            }
        }
        return -1;
    }
    static int findPivotDp(int []nums){
        int start=0;
        int end=nums.length-1;
        while (start<= end) {
            int mid = start+(end-start)/2;
            //case 1
            if (mid<end && mid>nums[mid+1]) {
                return mid;
            }
            //case 2
            if (mid>end && mid<nums[mid-1]) {
                return mid-1;
            }
            //case 3
         if (nums[start]==nums[mid] && nums[end]== nums[mid]) {
            if (nums[start]>nums[start+1]) {
                return start;
            }
            start++;
            if (nums[end]<nums[end-1]) {
                return end-1;
            }
            end--;
            
         }
         else if (nums[start]<nums[mid] || (nums[start]==nums[mid] && nums[end]<nums[mid])) {
            return start=mid=+1;
            
         }
         else{
            return end=mid-1;
         }

        }
        return -1;
    }
}
