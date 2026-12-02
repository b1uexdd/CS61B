package deque;

public class LinkedListDeque<T> {
    public class Node {
        public T item;
        public Node next;
        public Node prev;
        public Node(Node m, T i, Node n) {
            item = i;
            next = n;
            prev = m;
        }
    }

    private Node sentinel;

    public LinkedListDeque() {
        sentinel = new Node(null,null, null);
        sentinel.next = sentinel;
        sentinel.prev = sentinel;
        size = 0;
    }

    public void addFirst(T i){
        Node first = new Node(sentinel, i, sentinel.next);
        sentinel.next = first;
        first.next.prev = first;
        size += 1;
    }

    public void addLast(T x){
        Node last = new Node(sentinel.prev, x, sentinel);
        sentinel.prev.next = last;
        sentinel.prev = last;
        size += 1;
    }

    private int size;
    public int size(){
        return size;
    }

    public boolean isEmpty(){
        return sentinel.next == sentinel;
        }

    public void printDeque() {
        Node m = sentinel;
        while(m.next != sentinel){
            IO.print(m.next.item + " ");
            m = m.next;
        }
        IO.println();
    }

    public T removeFirst() {
        if(size != 0) {
            Node first = sentinel.next;
            sentinel.next = first.next;
            first.next.prev = sentinel;
            size -= 1;
            return first.item;
        }else{
            return null;
        }
    }

    public T removeLast(){
        if(size != 0){
            Node last = sentinel.prev;
            sentinel.prev = last.prev;
            last.prev.next = sentinel;
            size -= 1;
            return last.item;
        }else {
            return null;
        }
    }

    public T get(int index) {
        if (index >= size || index < 0) {
            return null;
        } else {
            int i = 0;
            Node first = sentinel.next;
            while (i < index) {
                first = first.next;
                i += 1;
            }
            return first.item;
        }
    }

    private T helperget(int index, Node m){
        if(m == sentinel){
            return null;
        }
        if(index == 0) {
            return m.item;
        }else{
            return helperget(index - 1, m.next);
        }
    }

    public T getRecursive(int index){
        return helperget(index, sentinel.next);
    }
}
