class FrontMiddleBackQueue {
    LinkedList<Integer> list;
    public FrontMiddleBackQueue() {
        list = new LinkedList<>();

    }
    
    public void pushFront(int val) {
        if(list.size() >= 1){
            list.addFirst(val);
        }else list.add(val);
    }
    
    public void pushMiddle(int val) {
        list.add(list.size() / 2, val);
    }
    
    public void pushBack(int val) {
        if(list.size() >= 1){
            list.addLast(val);
        }else list.add(val);
    }
    
    public int popFront() {
        if(list.size() >= 1){
            return list.removeFirst();
        }else return -1;
    }
    
    public int popMiddle() {
        if(list.isEmpty()) return -1;
        return list.remove((list.size()-1)/2);
    }
    
    public int popBack() {
        if(list.size() >= 1){
            return list.removeLast();
        }else return -1;
    }
}

/**
 * Your FrontMiddleBackQueue object will be instantiated and called as such:
 * FrontMiddleBackQueue obj = new FrontMiddleBackQueue();
 * obj.pushFront(val);
 * obj.pushMiddle(val);
 * obj.pushBack(val);
 * int param_4 = obj.popFront();
 * int param_5 = obj.popMiddle();
 * int param_6 = obj.popBack();
 */