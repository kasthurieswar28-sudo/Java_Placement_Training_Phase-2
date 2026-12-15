package day5;

public class linkedListProduct {

		// TODO Auto-generated method stub
		public static int ProductOfNodes(Node head) {
	        int product = 1;
	        Node current = head;

	        while (current != null) {
	            product *= current.data;
	            current = current.next;
	        }

	        return product;
	    }

	    public static void main(String[] args) {

	        Node head = new Node(10);
	        head.next = new Node(20);
	        head.next.next = new Node(30);
	        head.next.next.next = new Node(40);
	    	   

	        System.out.println("product of nodes: " + ProductOfNodes(head));

	}

}
