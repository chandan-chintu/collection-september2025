package listexample;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class LinkedListExample {
    public static void main(String[] args) {
        // wrapper class example
//        int a=10;
//        int b= null;
//        Integer c=null;

        // declare
        List<Integer> list1 = new LinkedList<>();

        //add elements to list
        list1.add(23);
        list1.add(44);
        list1.add(78);
        list1.add(32);
        //list1.add(null);
        list1.add(23);
        //list1.add(null);

        System.out.println("list1 is : "+list1);

        // remove data
        list1.remove(3);
        //list1.remove(5);

        System.out.println("list1 after removing 1st and 5th index elements : "+list1);

        // search data
        System.out.println("3rd index element in list1 is  :"+list1.get(3));
        System.out.println("1st index element in list1 is  :"+list1.get(1));

        //size
        System.out.println("list1 size is : "+list1.size());

        // sort
        Collections.sort(list1);
        System.out.println("list1 after sorting is : "+list1);

        // traverse
        System.out.println("traversing using foreach loop");
        for(Integer l1 : list1){
            System.out.println(l1);
        }
    }
}
