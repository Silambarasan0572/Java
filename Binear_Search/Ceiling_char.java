package Binear_Search;

public class Ceiling_char {
    public static void main(String[] args) {
        char[] Ceiling_char={'c','f','j'};
        char letter='d';
        System.out.println(ceiling2(Ceiling_char, letter));
    }
    static int ceiling2(char[] Ceiling_char,char letter){
        int start=0;
        int end=Ceiling_char.length-1;
        while (start<=end) {
            int mid =start+(end-start)/2;
            if (letter<Ceiling_char[mid]) {
                end=mid-1;
            }
            else{
                start=mid+1;
            }
        }
        return Ceiling_char[start % Ceiling_char.length-1];
    }
}
