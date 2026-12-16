package day6;

import java.util.Stack;

public class Reverse_using_Stack {

    static String reverse(String text) {
    Stack<Character> st = new Stack<>();

        for (char c : text.toCharArray()) {
            st.push(c);
        }

        StringBuilder sb = new StringBuilder();

        while (!st.isEmpty()) {
            sb.append(st.pop());
        }

        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(reverse("Hello"));
    }
}