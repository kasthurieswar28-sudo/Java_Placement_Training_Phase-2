
package day8;

public class CountNodesInTree {
	
    static class Node {
        int data;
        Node left, right;
        Node(int data) {
            this.data = data;
        }
    }
    int temp = 0;
    int count(Node head) {
        if (head != null) {
            temp++;
            count(head.left);
            count(head.right);
        }
        return temp;
    }
    public static void main(String[] args) {
        CountNodesInTree obj = new CountNodesInTree();

        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);

        System.out.println(obj.count(root));
    }
}
