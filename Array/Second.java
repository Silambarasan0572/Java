package Array;

public class Second {
    public static void main(String[] args) {
        int []nums={1,8,2,6,5};
        seclargest(nums);
        

    }
    static void seclargest(int []arr){
        int max=arr[0];
        int second=-1;
        for(int i=1;i<arr.length;i++){
            if (arr[i]>max) {
                second=max;
                max=arr[i];
                // System.out.println(max);
            }
            if (arr[i]>second && arr[i]<max) {
                second=arr[i];
            }
        }
        System.out.println("Your second largest num : "+second);
    }
}
