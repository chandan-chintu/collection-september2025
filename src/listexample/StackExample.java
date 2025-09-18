package listexample;

import java.util.Stack;

public class StackExample {
    public static void main(String[] args) {
        Stack<Integer> stk1 = new Stack<>();

        stk1.push(12);
        stk1.push(23);
        stk1.push(44);
        stk1.push(null);
        stk1.push(23);
        stk1.push(89);
        System.out.println("stk1 is : "+stk1);

        stk1.pop();
        System.out.println("stk1 after 1st pop : "+stk1);
        stk1.pop();
        System.out.println("stk1 after 2nd pop : "+stk1);

        System.out.println("traverse stk1");
        for (Integer s1 : stk1){
            System.out.println(s1);
        }

    }
}
