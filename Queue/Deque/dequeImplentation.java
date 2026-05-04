
public class dequeImplentation {
    public static class Node{
        int data;
        Node next;
        Node prev;
        Node (int data){
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }
    static class Deque{
        Node front;
        Node rear;
        int size;
        Deque(){
            front= rear = null;
            size = 0;
        }
        boolean isEmpty(){
            if(size == 0) return true;
            else return false;
        }
        int size(){
            return size;
        }
        void insertionFront(int data){
            Node newNode = new Node(data);
            if(front == null) { // Deque is empty
                rear = front  = newNode;
            }
            else{
                newNode.next = front;
                front.prev = newNode;
                front = newNode;
            }
            size++;
        }
        void insertionRear(int data){
            Node newNode = new Node(data);
            if(rear == null){//Deque is empty
                front = rear = newNode;    
            }
            else{
                newNode.prev = rear;
                rear.next = newNode;
                rear = newNode;
            }
            size++;
        }
        void deleteFront(){
            if(size == 0) System.out.println("Deque is empty");
            else{
                front = front.next;
                if(front == null) rear = null;
                else front.prev = null;
                size--;
            }
            
        }
        void deleteRear(){
            if(size == 0) System.out.println("Deque is empty");
            else{
                rear = rear.prev;
                if(rear == null) front = null;
                else rear.next = null;
                size--;
            }
            
        }
        int getFront(){
            if(size == 0) return-1;
            return front.data;
        }
        int getRear(){
            if(size == 0) return-1;
            return rear.data;
        }
        void display(){
            if(size == 0) System.out.println("Deque is empty");
            Node temp = front;
            while (temp!=null) {
                System.out.print(temp.data+" ");
                temp = temp.next;    
            }
            System.out.println();
        }

    }
    public static void main(String[] args) {
        Deque q = new Deque();
        q.display();
        q.insertionRear(10);
        q.insertionRear(20);
        q.insertionRear(30);
        System.out.println(q.getFront());
        System.out.println(q.getRear());
        q.display();
   
        
        
    }
    
}
