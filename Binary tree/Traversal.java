import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

class Node{
    int val;
    Node left;
    Node right;
    Node(int val){
        this. val = val;
    }
}

public class Traversal {
    public static class pair {
        Node node;
        int level;
        pair(Node node, int level){
            this.node = node;
            this.level = level;
        }
    }
    
    static int n;
    private static void preorder(Node root){
        if(root == null) return ;
        System.out.print(root.val+" ");
        preorder(root.left);
        preorder(root.right);
    }
    private static void inorder(Node root){
        if(root == null) return ;
        inorder(root.left);
        System.out.print(root.val+" ");
        inorder(root.right);
    }
    private static void postorder(Node root){
        if(root == null) return ;
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.val+" ");
    }
    private static void levelorder(Node root){
        Queue<Node> q = new LinkedList<>();
        if(root != null) q.add(root);
        while(q.size()>0){
            Node front = q.remove();
            System.out.print(front.val+" ");
            if(front.left!= null) q.add(front.left);
            if(front.right!= null) q.add(front.right);
        }
    }

    private static void levelOrder(Node root){
        int prevlevel = 0;
        Queue<pair> q = new LinkedList<>();
        if(root != null) q.add(new pair(root, 0));
        while(q.size()>0){
            pair front = q.remove();
            Node temp = front.node;
            int lvl = front.level;
            if(lvl!= prevlevel){
                System.out.println();
                prevlevel++;
            }
            System.out.print(temp.val+" ");
            if(temp.left!= null)  q.add(new pair(temp.left, lvl+1));
            if(temp.right!= null) q.add(new pair(temp.right, lvl+1));
        }
    }

    private static void nthLevel(Node root, int level){
        if(root == null) return;
        if(level == n) System.out.print(root.val+" ");
        nthLevel(root.left, level+1); 
        nthLevel(root.right, level+1); 
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Node a = new Node(1);
            Node b = new Node(41);
            Node c = new Node(3);
            Node d = new Node(2);
            Node e = new Node(6);
            Node f = new Node(5);
            a.left = b; a.right = c;
            b.left = d; b.right = e;
            c.right = f;
            preorder(a);
            System.out.println();
            inorder(a);
            System.out.println();
            postorder(a);
            System.out.println();
            levelOrder(a);
            System.out.println();
            n = sc.nextInt();
            nthLevel(a, 0);
    }
    
}
