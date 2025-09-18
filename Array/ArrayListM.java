package Array;

import java.util.Scanner;
import java.util.*;
import java.util.ArrayList;


public class ArrayListM {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
       
       ArrayList<Integer> list = new ArrayList<>(10);

       list.add(10);
       list.add(30);
       list.add(70);
       list.add(80);
       list.add(90);
       list.add(100);

       System.out.print(list);
       list.set(0, 20);
       System.out.print(list);
        
    }
}
