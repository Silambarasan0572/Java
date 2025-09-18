package Binear_Search;

public class SearchPivot {
    public static void main(String[] args) {
        //insex=  (0,1,2,3,4,5,6)
        int []arr={2,4,6,7,0,1,2};
        System.out.println(findPivot(arr));
        
    }
    static int findans(int []arr,int targat){
        int pivot=findPivot(arr);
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
    static int findPivot(int []nums){
        int start=0;
        int end=nums.length-1;
        while (start<= end) {
            int mid = start+(end-start)/2;
            //case 1
            if (mid<end && mid>nums[mid+1]) {
                return mid;
            }
            //case 2
            if (mid>start && mid<nums[mid-1]) {
                return mid;
            }
            //case 3
           if (nums[mid]>= nums[start]) {
                    end=mid-1;
           }
           //case 4
           else{
            start=mid+1;
           }

        }
        return -1;
    }
}
