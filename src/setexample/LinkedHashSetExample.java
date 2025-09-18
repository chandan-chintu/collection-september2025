package setexample;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashSetExample {
    public static void main(String[] args) {

        Set<String> set1 = new LinkedHashSet<>();

        set1.add("Mango");
        set1.add("Guava");
        set1.add(null);
        set1.add(null);
        set1.add("Mango");
        set1.add("Grapes");
        set1.add("Orange");

        System.out.println("set1 is :"+set1);

        set1.remove("Grapes");
        System.out.println("set1 after remove : "+set1);

        System.out.println("traversing set1");
        for(String s1 : set1){
            System.out.println(s1);
        }


    }
}
