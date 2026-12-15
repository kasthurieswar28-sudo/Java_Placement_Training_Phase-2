package day5;

public class ReverseLinkedList {
	static Node build(int... arr) {
        Node head = new Node(arr[0]);
        Node temp = head;

        for (int i = 1; i < arr.length; i++) {
            temp.next = new Node(arr[i]);
            temp = temp.next;
        }
        return head;
    }

	public static Node reverse(Node head) {
		Node current =head;
		Node prev=null;
		while(current!=null) {
			Node nextnode=current.next;
			current.next=prev;
			prev=current;
			current=nextnode;
		}
		return prev;
	}
    public  static void print(Node head) {
    	   Node current=head;
    	   while(current!=null) {
    		System.out.print(current.data+" ");
    	    current=current.next;	
    }
    }
		public static void main(String[] args) {
		Node head=build(1,2,3,4,5);
		head=reverse(head);
		print(head);

	}
}


