package day5;

public class MaximunElement {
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
		Node head=build(1,3,4,5,7,9);
		Node current=head;
		int min=head.data;
		int max=head.data;
		while(current!=null) {
			if(current.data>max) {
				max=current.data;
			}
			if(current.data<min) {
				min=current.data;
			}
			current=current.next;
		}
		System.out.println("Maxmimun_value: "+max);
		System.out.println("Minimun_value: "+min);
	}

}
