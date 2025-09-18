package Binear_Search;

public class  Order_agnosticBS{
        public static void main(String[] args) {
            //indexarr{0,1,2,3,4,5,6,7,8, 9, 10}
            int[] arr={2,3,4,5,6,7,8,9,10,11,12};
            int target =9;
            int ans=find(arr, target);
            System.out.println(ans);

        }
        static int find(int []arr,int target){
            int st=0;
            int end=arr.length-1;
            //we find the acendding or desecding 
            boolean FindASDS=arr[st]<arr[end]; 
                //find the st is less then or greaterthen 
            while (st<=end) {
                //find the mid 
                int mid=st+(end-st)/2;
               
            
            if (arr[mid]==target) {
                return mid;
            }
           
            if (FindASDS) {
                if (target<arr[mid]) {
                    end=mid-1;
                }
                else{
                    st=mid+1;
                }
            }
            else{
                if (target>arr[mid]) {
                    end=mid-1;
                }
                else{
                    st=mid+1;
                }
            }
            
        }
        return -1;
    }
}
