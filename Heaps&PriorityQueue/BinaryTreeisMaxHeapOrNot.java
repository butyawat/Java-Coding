class Node{
    int val;
    Node left;
    Node right;
    Node(int val){
        this.val = val;
    }
}
public class BinaryTreeisMaxHeapOrNot {
    private static boolean isMaxHeap(Node root){
        int n = size(root);
        return isHeap(root) && isCBT(root, 0, n);
    }
    private static boolean isCBT(Node root, int i, Integer n){
        if(root == null) return true;
        return isCBT(root.left, 2*1+1, n) &&  isCBT(root.right, 2*1+2, n);
    }
    private static boolean isHeap(Node root){
        if(root == null) return true;
        if(root.left!=null){
            if(root.left.val>root.val) return false;
        }
        if(root.right!=null){
            if(root.right.val>root.val) return false;
        }
        return isHeap(root.left) && isHeap(root.right);
        
    }
    private static int size(Node root){
        if(root == null) return 0;
        return 1+size(root.left)+size(root.right);
    }
    public static void main(String[] args) {
        
        Node a = new Node(18);
        Node b = new Node(15);
        Node c = new Node(10);
        Node d = new Node(7);
        Node e = new Node(12);
        Node f = new Node(5);
        Node g = new Node(3);
        a.left = b;
        a.right = c;
        b.left = d;
        b.right = e;
        c.left = f;
        c.right = g;
         
       System.out.println(isHeap(a));
    }
    
}
