package day8;


public class MaxValue {
	static class Node {
        int data;
        Node left, right;
        Node(int data) {
            this.data = data;
        }
    }
    static int maxValue(Node head) {
        if (head == null) {
            return Integer.MIN_VALUE;
        }
        return Math.max(head.data,
                Math.max(maxValue(head.left), maxValue(head.right)));
    }
    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        System.out.println(maxValue(root));
    }
}
