//package Queue;


public class linkedListImplementation {
    public static class Node{
        int val;
        Node next;
        Node(int val){
            this.val = val;
            this.next = null;
        }
    }
    public static class queueLL{
        Node head = null;
        Node tail = null;
        int size = 0;
        public void add(int x){
            Node temp = new Node(x);
            if(size ==0){
                head = tail = temp;
            }
            else{
                tail.next = temp;
                tail = temp;
            }
            size++;
        }
        public int peek(){
            if(size==0) return-1;
            return tail.val;
        }
        public int remove(){
            if(size==0){
                System.out.println("queue is full ");
                return -1; 
            }
            int x = head.val;
            head = head.next;
            size --;
            return x;
        }
        public boolean isEmpty(){
            if (size==0) return true;
            else return false;
        }
        public void display(){
            Node temp = head;
            while (temp!=null) {
                System.out.print(temp.val+" ");
                temp = temp.next;
            }
            System.out.println();
        }
        public int size(){
            return size;
        }

    }
    public static void main(String[] args) {
        queueLL q = new queueLL();
        q.add(12);
        q.add(13);
        q.add(14);
        q.add(15);
        q.add(16);
        q.display();
        System.out.println(q.remove());
        System.out.println(q.peek());
        System.out.println(q.isEmpty());
        System.out.println(q.size());
        q.display();
        
    }
    
}
