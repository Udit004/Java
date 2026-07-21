import java.util.Scanner;

public class BSTSearch {
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data){
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    public static Node create(Node root, int data){
        if(root == null) return new  Node(data);
        if(root.data < data) {
            root.right = create(root.right, data);
        } else if (root.data > data) {
            root.left = create(root.left, data);
        }

        return root;
    }

    static boolean search(Node root, int num){
        if(root == null) return false;
        if(root.data == num) return true;
        if(num < root.data){
            return search(root.left, num);
        }
        return search(root.right, num);
    }

    static void inorder(Node root){
        if(root == null){
            return;
        }
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Node root = null;
        int n;
        System.out.println("entre the no of nodes: ");
        n = sc.nextInt();
        for(int i=0; i<n; i++){
            int value = sc.nextInt();
            root = create(root, value);
        }
        System.out.println("enter the number to search: ");
        int num = sc.nextInt();
        System.out.println(search(root,num));

        inorder(root);
        sc.close();

    }
}
