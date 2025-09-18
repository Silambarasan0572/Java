package Binear_Search;

public class InfinityArray {
    public static void main(String[] args) {
        int []arr={1,2,3,4,5,6,7,8,9,10};
        int target=5;
        System.out.println(ans(arr, target));

    }
    //first check out this then go to the bsearch
    static int ans(int arr[],int target){
        int start=0;
        int end=1;
        while (target>arr[end]) {
            //if here i used one temp is newSt;
            int NewSt=end+1;
            end=end+(end-start+1)*2;
            //the new start is become here old start
            start=NewSt;
        }
        return Bsearch(arr, target, start, end);
    }
    static int Bsearch(int []arr,int target, int start,int end){
        while (start<=end) {
            int mid=start+(end-start)/2;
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
}
