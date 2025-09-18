package Binear_Search;

public class Find_mountain_Hard {
    public static void main(String[] args) {
        //         0 1 2 3 4 5 6 7 8
        int[] arr={1,2,3,4,5,4,3,2,1};
        int target=5;
        System.out.println(ans(arr, target));
    }
    static int ans(int []arr,int target){
         int peak = Mountain(arr);
        
        // First half (ascending)
        int Oastic = OrderAnostic(arr, target, 0, peak, true);
        if (Oastic != -1) {
            return Oastic;
        }
        
        // Second half (descending)
        return OrderAnostic(arr, target, peak + 1,arr.length- 1, false);
    }
    static int Mountain(int []arr){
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
        return start;
    }

    static int OrderAnostic(int [] arr, int target, int st, int end, boolean FindASDS) {
        while (st <= end) {
            int mid = st + (end - st) / 2;
         
            if (arr[mid] == target) {
                return mid;
            }

            if (FindASDS) { // ascending
                if (target < arr[mid]) {
                    end = mid - 1;
                } else {
                    st = mid + 1;
                }
            } else { // descending
                if (target >arr[mid]) {
                    end = mid - 1;
                } else {
                    st = mid + 1;
                }
            }
        }
        return -1;
    }
}
