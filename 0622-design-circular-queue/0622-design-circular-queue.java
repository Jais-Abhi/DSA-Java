class MyCircularQueue {
    class Node{
        int val;
        Node next;
        Node(int val){
            this.val = val;
            this.next = null;
        }
    }
    Node front;
    Node rear;
    int size;
    int capacity;

    public MyCircularQueue(int k) {
        front  = null;
        rear = null;
        size = 0;
        capacity = k;
    }
    
    public boolean enQueue(int value) {
        if(size == 0) {
            front = new Node(value);
            rear = front;
            rear.next = front;
            size++;
            return true;
        }
        else if(size< capacity){
            Node temp = new Node(value);
            rear.next = temp;
            rear = rear.next;
            rear.next = front;
            size++;
            return true;
        }
        else return false;
    }
    
    public boolean deQueue() {
        if(size>0){
            front = front.next;
            rear.next = front;
            size--;
            return true;
        }
        else return false;
    }
    
    public int Front() {
        
        return isEmpty() ? -1 : front.val;
        
    }
    
    public int Rear() {
        return isEmpty() ? -1 : rear.val;
    }
    
    public boolean isEmpty() {
        return size==0;
    }
    
    public boolean isFull() {
        return size == capacity;
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */