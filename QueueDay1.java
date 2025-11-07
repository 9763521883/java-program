public class QueueDay1 {
    public static void main(String[] args) {
       int front, rear, size;
       int capacity;
       int[] queue;
       
       Queue(int capacity){
        this.capacity = capacity;
        front = 0;
        reat = -1;
        size = 0;
        queue = new int[capacity];
       }
       void enqueue(int item){
        if(size==capacity){
            System.out.println("Queue is full");
            return;
        }
        rear =(rear+1)%capacity;
        queue[rear]=item;
        size++;
        System.out.println(item+"inserted into queue");
       }
       void dequeue(){
        if(size==0){
            System.out.println("Queue is empty");
            return;
        }
        int remove = queue[front];
        front = (front + 1)%capacity;
        size--;
        System.out.println(remove+"removed from queue");
       }
       void 
    }
}
