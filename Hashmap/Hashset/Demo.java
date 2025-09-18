package Hashmap.Hashset;

import java.util.HashSet;

public class Demo {
    public static void main(String[] args) {
        HashSet <Integer> map=new HashSet<>();
        //it's not allowed the duplicate value or element
        map.add(59);
        map.add(49);
        map.add(59);
        System.out.println(map);
    }
}
