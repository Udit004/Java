import java.util.Scanner;

public class BSTsuccessor {

    static class Node {
        int data;
        Node left, right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public static int inOrderSuccessor(Node root, int k) {
        int successor = -1;
        while(root != null) {
            if(k < root.data){
                successor = root.data;
                root = root.left;
            } else { // (k >= root.data)
                root = root.right;
            }
        }

        return successor;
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

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Node root = null;

        System.out.print("enter no of elements: ");
        int n = sc.nextInt();
        System.out.print("enter the elements: ");
        for(int i=0; i<n; i++){
            int value = sc.nextInt();

            root = create(root, value);
        }

        System.out.print("whose successor you want to find: ");
        int key = sc.nextInt();
        int result = inOrderSuccessor(root,key);
        System.out.print(result);
        sc.close();
    }
}
