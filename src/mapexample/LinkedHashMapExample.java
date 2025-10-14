package mapexample;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapExample {
    public static void main(String[] args) {
            Map<Integer,String> map1 = new LinkedHashMap<>();
            map1.put(107,"Guava");
            map1.put(103,"Mango");
            map1.put(101,"Banana");
            map1.put(104,"Pineapple");
            map1.put(105,"Apple");
            map1.put(null,"Pomegranate");
            map1.put(103,"Pomegranate");// the new value will get updated and previous value will be removed
            map1.put(106,"Mango");
            map1.put(null,"Orange");// the new value will get updated and previous value will be removed
            map1.put(111,null);
            map1.put(102,null);

        System.out.println("map1 is : "+map1);
//add some lines
        map1.remove(111);
        System.out.println("map after removing 111 key is :"+map1);
//dummy lines
        //traversing in map
        System.out.println("traversing inside map");
        for(Map.Entry m1 : map1.entrySet()){
            System.out.println(m1.getKey()+"----"+m1.getValue());
        }
    }
}
