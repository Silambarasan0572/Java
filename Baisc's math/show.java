public class show {

    int a=10;
       public void one (){
        int a=20;
        System.out.println(this.a);
    }
    public static void main(String[] args) {
        show obj=new show();
        obj.one();
    }
}