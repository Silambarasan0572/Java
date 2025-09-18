package Array;

public class Seclargest {
    public static void main(String[] args) {
        int []arr={1,2,3,4,5,6,7};
        int largest=arr[0];
        int sec=-1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==largest){
                i++;
            }
            if (arr[i]>largest) {
                sec=largest;
                largest=arr[i];
            }
            else if (arr[i]<largest && arr[i]>sec) {
                sec=arr[i];
            }
        }
         System.out.print("your second in array :"+sec);
    }
}
