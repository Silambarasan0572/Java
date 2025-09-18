package condition;

public class q6 {
    public static void main(String[] args) {
        int costPrice=1000; 
        int sellingPrice=1000;
        if (sellingPrice==costPrice) {
            System.out.println("netheir");
        }
        else if (costPrice>sellingPrice) {
            System.out.println("loose");
        }
        else{
            System.out.println("profite");
        } 
    }
}
