

package day6;

public class Stack {
    static int[] arr = new int[5];
    int top = -1;

    public void push(int value) {
        if (top == arr.length - 1) {
            System.out.println("Stack Overflow");
            return;
        }
        top++;
        arr[top] = value;
        System.out.println(value + " pushed");
    }
    public void pop() {
        if (top == -1) {
            System.out.println("Stack Underflow");
            return;
        }
        System.out.println(arr[top] + " popped");
        top--;
    }
    public static void main(String[] args) {
        Stack st = new Stack();

        st.push(10);
        st.push(20);
        st.push(30);

        st.pop();
        st.pop();
        st.pop();
        st.pop();
    }
}
	