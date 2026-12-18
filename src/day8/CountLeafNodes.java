package day8;

public class CountLeafNodes {
	static class Node {
        int data;
        Node left, right;
        Node(int data) {
            this.data = data;
        }
    }
    int temp = 0;
    int count(Node node) {
        if (node == null) {
        	return 0;
        }
        if(node.left==null &&node.right==null) {
        	return 1;
        }
		return count(node.left)+count(node.right);
        
    }
    public static void main(String[] args) {
    	CountLeafNodes obj = new CountLeafNodes();

        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);

        System.out.println(obj.count(root));
    }

}
