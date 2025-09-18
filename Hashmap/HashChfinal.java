package Hashmap;

import java.util.*;

import javax.swing.text.html.parser.Entity;
 class InnerHashChfinal<K,V> {
     ArrayList< LinkedList <Entity>> list;
        private int size=0;
        private float lf=0.5f;
      public  InnerHashChfinal(){
            list=new ArrayList<>();
            for(int i=0;i<10;i++){
                list.add(new LinkedList<>());
            }
        }
        public void put (K key,V value){
                int hash=Math.abs(key.hashCode()%list.size());
                LinkedList<Entity> find= list.get(hash);
                for(Entity entry:find){
                  if (entry.key.equals(key)) {
                    entry.value=value;
                    return;
                  }
                }
        }

        public V get(K key){
             int hash=Math.abs(key.hashCode()%list.size());
                LinkedList<Entity> find= list.get(hash);
                for(Entity entry:find){
                  if (entry.key.equals(key)) {
                    return entry.value;
                  }
                }
                return null;
        }
        public void remove(K key){
             int hash=Math.abs(key.hashCode()%list.size());
                LinkedList<Entity> find= list.get(hash);
                Entity target=null;
                 for(Entity entry:find){
                  if (entry.key.equals(key)) {
                    target=entry;
                    break;
                  }
                }
                find.remove(target);
                size--;
        }

        public boolean containsKey(K key){
            return get(key)!=null;
        }
        @Override
         public String toString(){
            StringBuilder builder=new StringBuilder();
            builder.append("{");
            for(LinkedList<Entity> find:list){
              for(Entity ans:find){
                builder.append(ans.key);
                 builder.append("=");
                  builder.append(ans.value);
                   builder.append(",");

              }
              
            }
                builder.append("}");
                return null;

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


public class HashChfinal {
    public static void main(String[] args) {
        
    }
}
