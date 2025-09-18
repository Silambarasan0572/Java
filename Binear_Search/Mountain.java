package Binear_Search;

public class Mountain {
    public static void main(String[] args) {
        int []arr={12,3,4,56,7,4,1};
        System.out.println(Bsearch(arr));
    }
    static int Bsearch(int []arr){
        int start=0;
        int end=arr.length-1;
        while (start<end) {
            int mid=start+(end-start)/2;
            if (arr[mid]<arr[mid+1]) {
                end=mid;
            }
            else{
                start=mid+1;
            }
        }
        return end; //both are same answer start and end
    }
}
