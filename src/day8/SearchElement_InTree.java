package day8;

public class SearchElement_InTree {
	static class Node{
		int data;
		Node left,right;
		Node(int data){
			this.data=data;
		}
	}
	 static void print(Node head) {
		if(head==null) {
			return;
		}
		print(head.left);
		System.out.print(head.data+" ");
		print(head.right);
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
	static boolean search(Node root,int target) {
		if(root!=null) {
			if(target==root.data) return true;
			if(root.data<target) return search(root.right,target);
			else if(root.data>target) return search(root.left,target);
		}
		return false;
	}
	public static void main(String[] args) {
		Node root=new Node(1);
		add(root,2);
		add(root,3);
		print(root);
		System.out.print(search(root,3));
	}
}
