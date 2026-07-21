import java.util.*;

public class createBST {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public static Node create(Node root, int data) {

        // Tree is empty
        if (root == null) {
            return new Node(data);
        }

        // Go to left subtree
        if (data < root.data) {
            root.left = create(root.left, data);
        }

        // Go to right subtree
        else if (data > root.data) {
            root.right = create(root.right, data);
        }

        // Return the current root
        return root;
    }

    // Inorder Traversal
    public static void inorder(Node root) {

        if (root == null) {
            return;
        }

        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Node root = null;

        System.out.println("enter no of elements: ");
        int n = sc.nextInt();
        for(int i=0; i<n; i++){
            int value = sc.nextInt();

            root = create(root, value);
        }
        System.out.print("Inorder Traversal : ");
        inorder(root);


    }
}