import java.util.PriorityQueue;

public class BasicHeap {
    public static void main(String[] args){
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(20);
        System.out.println(pq+" " +pq.peek());
        pq.add(2);
        System.out.println(pq+" " +pq.peek());
        pq.add(4);
        System.out.println(pq+" " +pq.peek());
        pq.add(0);
        System.out.println(pq+" " +pq.peek());
        pq.remove();
        
    }    
}
