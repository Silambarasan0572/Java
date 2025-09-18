package Binear_Search;

public class DemoB2 {
    public static void main(String[] args) {
        int[]arr={1,2,3,5,6,7,8};
        int target=5;
        int ans=Find_BS(arr, target);
        System.out.println(ans);

    }
    static int Find_BS(int []arr,int target){
        int start=0;
        int end=arr.length-1;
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
}
