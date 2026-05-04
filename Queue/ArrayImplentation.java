//

public class ArrayImplentation {    
    public static class que{
        int f = -1;
        int r = -1;
        int size = 0;
        int[] arr = new int[5];
        public void add(int val){
            if(r== arr.length-1){
                System.out.println("Queue is full");
                return;
            }
            if(f==-1 && r==-1){
                f = r = 0;
                arr[r] = val;
            }
            else{
                arr[++r] = val;
            }
            size++;
        }
        public int remove(){
            //Check underflow condition
            if(size==0) return -1;
            int val = arr[f++];
            size--;
            return val;
        }
        public int peek(){
            if(size==0) return -1;
            return arr[f];
        }
        boolean isEmpty(){
            if(size==0) return true;
            else return false;
        }
        void display(){
            if(size==0) System.out.println("Queue is empty");
            else{
                for(int i = 0; i< size; i++){
                    System.out.print(arr[i]+" ");
                }
            }
            System.out.println();
        }
        public int size(){
            return size;
        }

    }
    public static void main(String[] args) {
        que q = new que();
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
