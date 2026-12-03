import java.util.*;
import java.io.*;
class Node{
    int data;
    Node left;
    Node right;

    Node(int d){
        this.data = d;
        this.left = null;
        this.right = null;
    }
}

class Diameter{

    static int i = -1;
    public static Node buildTree(int []a){
        i++;
        if(a[i] == -1){
            return null;
        }
        Node root = new Node(a[i]);
        root.left=buildTree(a);
        root.right=buildTree(a);

        return root;
    }
    //let's calculate the height of the tree first
    public static int height(Node root){
        if(root == null){
            return 0;
        }
        return Math.max(height(root.left) , height(root.right)) +1;
    }
    //now calculate the diameter using the height method
    public static int diameter(Node root){
        if(root == null)return 0;
        return Math.max(height(root), Math.max(diameter(root.left),diameter(root.right)));
    }
    public static void main(String[] args){
        int[] arr = {1, 2, 3, 4, -1, -1, -1, 5, -1, 6, -1, -1, 7, -1, -1};
        Node root = buildTree(arr);
        System.out.println("Root of this tree is "+ root.data);
        System.out.println("Height of the tree is ..."+height(root));
        System.out.println("The diameter of the tree is "+ diameter(root));
    }
}