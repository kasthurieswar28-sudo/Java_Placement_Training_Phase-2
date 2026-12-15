package day5;

public class MiddleElement {
	static Node build(int... arr) {
        Node head = new Node(arr[0]);
        Node temp = head;

        for (int i = 1; i < arr.length; i++) {
            temp.next = new Node(arr[i]);
            temp = temp.next;
        }
        return head;
    }
	public static Node middle(Node head) {
		//Node current=head;
		Node slow=head;
		Node fast=head;
		while(fast!=null && fast.next!=null) {
			slow=slow.next;
			fast=slow.next.next;			
	}
		return slow;
	}
	public static void main(String[] args) {
		Node head=build(1,2,3,4,5);
		int mid=(middle(head).data);
		System.out.println("Middle element is :"+mid);
	}
}

