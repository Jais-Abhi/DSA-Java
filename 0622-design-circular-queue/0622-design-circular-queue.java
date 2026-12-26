class MyCircularQueue {
    int[] arr;
    int front;
    int rear;
    int capacity;
    int size;
    public MyCircularQueue(int k) {
        arr = new int[k];
        front=0;
        rear=0;
        size=0;
        capacity = k;
    }
    
    public boolean enQueue(int value) {
        if(size ==0){
            arr[front] = value;
            size++;
            return true;
        }
        if(size<capacity){
            if(rear == arr.length-1){
                rear = 0;
                arr[rear] = value;
            }
            else{
                arr[rear+1] = value;
                rear++;
            }
            
            size++;
            return true;
        }
        else return false;
        
    }
    
    public boolean deQueue() {
        if(size == 1){
            arr[front] = -1;
            size--;
            return true;
        }
        if(size>0){
            arr[front] = -1;
            if(front == arr.length-1 ){
                front = 0;
            }
            else front++;
            size--;
            return true;
        }
        else return false;
    }
    
    public int Front() {
        return isEmpty() ? -1 : arr[front];
    }
    
    public int Rear() {
        return isEmpty() ? -1 : arr[rear];
    }
    
    public boolean isEmpty() {
        return size==0 ? true : false;
    }
    
    public boolean isFull() {
        return size == capacity ? true : false;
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