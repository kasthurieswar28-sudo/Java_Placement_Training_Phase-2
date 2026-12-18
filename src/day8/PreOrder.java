package day8;

public class PreOrder {
	static class Node{
		int data;
		Node left,right;
		Node(int data){
			this.data=data;
		}
	}
	 static void preorder(Node head) {
		if(head==null) {
			return;
		}
		System.out.print(head.data+" ");
		preorder(head.left);
		preorder(head.right);
	}
	public static void main(String[] args) {
		Node root=new Node(1);
		root.left=new Node(2);
		root.right=new Node(3);
		root.left.left=new Node(4);
		root.left.right=new Node(5);
		preorder(root);

}
}


