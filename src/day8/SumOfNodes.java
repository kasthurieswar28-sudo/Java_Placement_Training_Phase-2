package day8;


public class SumOfNodes {
	static class Node {
        int data;
        Node left, right;
        Node(int data) {
            this.data = data;
        }
    }
    int sum = 0;
    int count(Node head) {
        if (head != null) {
            sum+=head.data;
            count(head.left);
            count(head.right);
        }
        return sum;
    }
    public static void main(String[] args) {
     	SumOfNodes obj = new SumOfNodes();
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        System.out.println(obj.count(root));
    }
}
