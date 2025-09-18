package Linear_search;

public class Find_theeven {
    public static void main(String[] args) {
        int []arr={18,124,9,1764,198,1};
        int ans=Find_number(arr);
        System.out.println("your odd number of count is :"+ans);
    }
    
    //it's comman for even num or odd num both
    static int Find_number(int[] arr){
            int count=0;
            for(int value:arr){
                //thats ture means here to count the number 
                if (find_odd1(value)) {
                    count++;           
                     }
            }
            return count;
    }
    //digits processing after then that count of digits to find the even or odd 
    static boolean find_evenodd(int num){
            int finddigites=digits(num);
            if (finddigites%2==0) {
                return true;
            }
            return false;
            
        }
        //find the number of digits 
    static int digits(int num){
        int count=0;
        while (num>0) {
            count++;
            num/=10;
        }
        return count;
    }


    ///here after start by odd number finding processing 
    static int Find_odd(int[] arr){
            int count=0;
            for(int value:arr){
                //thats ture means here to count the number 
                if (find_evenodd(value)) {
                    count++;           
                     }
            }
            return count;
    }
    //digits processing after then that count of digits to find the even or odd 
    static boolean find_odd1(int num){
            int finddigites=digits(num);
            if (finddigites%2==0) {
                return false;
            }
            return true;
            
        }
        //find the number of digits 
    static int odddigits(int num){
        int count=0;
        while (num>0) {
            count++;
            num/=10;
        }
        return count;
    }
    }

