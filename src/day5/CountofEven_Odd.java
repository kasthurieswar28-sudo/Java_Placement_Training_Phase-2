package day5;

public class CountofEven_Odd {
	static Node build(int... arr) {
        Node head = new Node(arr[0]);
        Node temp = head;

        for (int i = 1; i < arr.length; i++) {
            temp.next = new Node(arr[i]);
            temp = temp.next;
        }
        return head;
    }
    public static void main(String[] args) {
        Node head = build(1, 2, 3, 4, 5);

        int even = 0, odd = 0;
        Node current = head;
        while (current != null) {
            if (current.data % 2 == 0)
                even ++;
            else
                odd ++;
            current = current.next;
        }
        System.out.println("Even count: " + even);
        System.out.println("Odd count: " + odd);


}
}
