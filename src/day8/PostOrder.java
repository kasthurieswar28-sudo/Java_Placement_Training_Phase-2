package day8;


public class PostOrder {
	static class Node{
		int data;
		Node left,right;
		Node(int data){
			this.data=data;
		}
	}
	 static void postorder(Node head) {
		if(head==null) {
			return;
		}
		postorder(head.left);
		postorder(head.right);
		System.out.print(head.data+" ");
	}
	public static void main(String[] args) {
		Node root=new Node(1);
		root.left=new Node(2);
		root.right=new Node(3);
		root.left.left=new Node(4);
		root.left.right=new Node(5);
		postorder(root);

}

}
