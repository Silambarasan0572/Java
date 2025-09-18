package Hashmap;
import java.util.*;
import org.w3c.dom.Entity;

class InnerMapusing_hash {

    private Entity[]num;
    public InnerMapusing_hash(){
        num=new Entity[100];

    }
    public void put(String key,String value) {
        int hash=Math.abs(key.hashCode()%num.length);
        num[hash]= new Entity(key,value) ;

    }
    public String get(String key){
         int hash=Math.abs(key.hashCode()%num.length);
         if (num[hash]!=null && num[hash].key.equals(key)) {
            return num[hash].value;
         }
         return null; 
    }
    public void remove(String key){
        int hash=Math.abs(key.hashCode()%num.length);
         if (num[hash]!=null && num[hash].key.equals(key)) {
            num[hash]=null;
         }
    }
    private class Entity {
            String key;
            String value;
            public Entity(String key,String value){
        this.key=key;
        this.value=value;
    }
    }

}

public class Mapusing_hash {
    public static void main(String[] args) {
        InnerMapusing_hash ans=new InnerMapusing_hash();
        ans.put("Ranjith","girl is santhiya");
         ans.put("Moorthy","girl is praveena");
          ans.put("Abi","girl is madurai"); 
          ans.put("Rahul","girl is nallranapalli");
          System.out.println(ans.get("Rahul"));
    }
}
