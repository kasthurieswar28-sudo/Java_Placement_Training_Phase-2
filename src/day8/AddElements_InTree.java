package day8;

public class AddElements_InTree {
	static class Node{
		int data;
		Node left,right;
		Node(int data){
			this.data=data;
		}
	}
	 static void print(Node node) {
		if(node==null) {
			return;
		}
		print(node.left);
		System.out.print(node.data+" ");
		print(node.right);
	}
	static void add(Node root,int val) {
		 if(root!=null) {
		 if(root.left==null) {
			 root.left=new Node(val);
		 }
		 else {
			root. right=new Node(val);
		 }
	 }
	}
	public static void main(String[] args) {
		Node root=new Node(1);
		add(root,2);
		add(root,3);
		print(root);
	}
}   
