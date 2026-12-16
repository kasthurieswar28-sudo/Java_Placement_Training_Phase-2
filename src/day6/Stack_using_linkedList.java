package day6;


public class Stack_using_linkedList {

    Node top = null;

    public void push(int value) {
        Node newNode = new Node(value);

        newNode.next = top;
        top = newNode;

        System.out.println(value + " pushed");
    }

    public void pop() {
        if (top == null) {
            System.out.println("Stack Underflow");
            return;
        }

        System.out.println(top.data + " popped");
        top = top.next;
    }

    public void peek() {
        if (top == null) {
            System.out.println("Stack is empty");
        } else {
            System.out.println("Top element: " + top.data);
        }
    }

    public void display() {
        Node temp = top;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }

        System.out.println();
    }

    public static void main(String[] args) {
        Stack_using_linkedList st = new Stack_using_linkedList();

        st.push(10);
        st.push(20);
        st.push(30);

        st.display();
        st.peek();

        st.pop();

        st.display();
    }
}