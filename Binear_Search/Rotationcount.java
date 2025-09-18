package Binear_Search;

public class Rotationcount {
    public static void main(String[] args) {
        //index    {0,1,2,3,4,5,6}
        int []nums={1,2,3,4,5,6};
        System.out.println(Rotationcounts(nums));
        
    }
    static int Rotationcounts(int []nums){
        int pivot=findPivot(nums);
        return pivot+1;
            
    }
    static int findPivot(int[]arr){
        int start=0;
        int end=arr.length-1;
        while (start<=end) {
            int mid=start+(end-start)/2;
            if (mid<end && arr[mid]>arr[mid+1]) {
                return mid;
            }
            if (mid>start && arr[mid]<arr[mid-1]) {
                return mid-1;

            }
            if (arr[mid]<=arr[start]) {
                return end=mid-1;
            }
            else{
                return start=mid+1;
            }

        }
        return -1;
    }
}
