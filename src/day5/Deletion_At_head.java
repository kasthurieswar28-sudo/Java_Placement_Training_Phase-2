package day5;

public class Deletion_At_head {
	static Node build(int... arr) {
		
	    if(arr.length==0) return null;
        Node head = new Node(arr[0]);
        Node temp = head;

        for (int i = 1; i < arr.length; i++) {
            temp.next = new Node(arr[i]);
            temp = temp.next;
        }
        return head;
    }
	public static void main(String[] args) {
		Node head=build(1,2,3,4,5);
		if(head!=null) {
			head=head.next;
		}
        print(head);
	}
	public  static void print(Node head) {
 	   Node current=head;
 	   while(current!=null) {
 		System.out.print(current.data+" ");
 	    current=current.next;	
 }
	}
}
