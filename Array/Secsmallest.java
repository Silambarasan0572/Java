package Array;

public class Secsmallest {
    public static void main(String[] args) {
          int []arr={1,2,3,4,5,6,7};
          int n=5;
          Secsmall(n, arr);   
             
        }
static void Secsmall(int n,int[] arr){
      int Secsmall=arr[0];
      int arrmax=Integer.MAX_VALUE;
        for(int i=1;i<arr.length;i++){
            if (arr[i]<Secsmall) { 
                arrmax=Secsmall;
                Secsmall=arr[i];

            }
            else if(arr[i]>Secsmall && arr[i]<arrmax){
                arrmax=arr[i];
            }   
            }
          if (arrmax==Integer.MAX_VALUE) {
            System.out.print("there no second smallest vaule");
          }
          else{
            System.out.println("your second smallest vaule : "+arrmax);
          }
}
}
