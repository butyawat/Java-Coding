public class circularQueueArray {
    public static class cqa{
    int front, rear = -1;
    int size = 0;
    int[] arr = new int[5];
    public void add(int val){
        if(size== arr.length){
            System.out.println("Circular queue is full");
            return;
        }
        else if(size==0){
            front = rear = 0;
            arr[0] = val;
        }
        else if (rear<arr.length-1) {
            arr[++rear] = val;            
        }
        else if (rear == arr.length-1) {
            rear = 0;
            arr[0] = val;                
        }
        size++;
    }
    public int remove(){
        if(size == 0) {
            System.out.println("Queue is Empty");
            return -1;
        }
        else{
            int val = arr[front];
            if(front == arr.length-1) front = 0;
            else front ++; size--;
            return val;
        }
    }
    public int peek(){
        if(size == 0){
            System.out.println("Queue is Empty");
            return-1;
        }
        return arr[rear];
    }
    public void display(){
        if(size == 0) {
            System.out.println("Queue is Empty");
            return;
        }
        else {
            for (int i = 0; i <= rear; i++) {
                System.out.print(arr[i]+" ");
            }
        }
       
        System.out.println();
    }
    public boolean isEmpty(){
        if(size == 0 )  return true;
        else return false;
    }
    public int size(){
        return size;
    }
        
    }
    public static void main(String[] args) {
        cqa q = new cqa();
        q.add(1);
        q.add(2);

        q.add(1);
        q.add(1);
        q.add(5);
        q.add(1);
        q.display();
        System.out.println(q.remove());
        System.out.println(q.peek());
        System.out.println(q.size());
    }
    
}
