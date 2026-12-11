package Day3;

import java.util.*;

public class Collections {

    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<>();

       
        a.add(40);
        a.add(10);
        a.add(30);
        a.add(20);
        System.out.println("Initial list: " + a);
        System.out.println("Element at index 1: " + a.get(1));
        a.set(2, 35); 
        System.out.println("After update: " + a); 
        java.util.Collections.sort(a);
        System.out.println("Sorted list: " + a);     
        a.remove(0); 
        System.out.println("After removal: " + a);
        System.out.println("Final elements: ");
        for (int num : a) {
            System.out.println(num + " ");
        }
        a.lastIndexOf(a);
        System.out.println("Last Index is :  "+a);
        a.clear();
        System.out.println("After Clearing : "+a);
    }
}