public class Variables {
    //Static variable
    static  String name="simbu";

    //instance variable
     int name2=5;
    public static void main(String[] args) {
        System.out.println(name);

        Variables v=new Variables();
        System.out.println(v.name2);
        //Local variable
        String name3="three";
        System.out.println(name3);


    }
}
