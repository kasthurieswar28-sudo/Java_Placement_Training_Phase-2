package day8;
public class HeightOfTree {
	static class Node {
        int data;
        Node left, right;
        Node(int data) {
            this.data = data;
        }
    }
    static int height(Node head) {
        if (head == null) {
            return 0;
        }
       return 1+Math.max(height(head.left), height(head.right));
    }
    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        System.out.println(height(root));
    }
}
