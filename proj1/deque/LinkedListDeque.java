package deque;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class LinkedListDeque<T> implements Deque<T>, Iterable<T>{
    public class Node {
        public T item;
        public Node next;
        public Node prev;
        private Node(Node m, T i, Node n) {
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

    @Override
    public void addFirst(T i){
        Node first = new Node(sentinel, i, sentinel.next);
        sentinel.next = first;
        first.next.prev = first;
        size += 1;
    }

    @Override
    public void addLast(T x){
        Node last = new Node(sentinel.prev, x, sentinel);
        sentinel.prev.next = last;
        sentinel.prev = last;
        size += 1;
    }

    private int size;
    @Override
    public int size(){
        return size;
    }

    @Override
    public void printDeque() {
        Node m = sentinel;
        while(m.next != sentinel){
            IO.print(m.next.item + " ");
            m = m.next;
        }
        IO.println();
    }

    @Override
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

    @Override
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

    @Override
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

    @Override
    public Iterator<T> iterator(){
        return new LinkedListIterator();
    }

    private class LinkedListIterator implements Iterator<T>{
        private Node pos;

        public LinkedListIterator(){
            pos = sentinel;
        }

        @Override
        public boolean hasNext(){
            return pos.next != sentinel;
        }

        @Override
        public T next(){
            if(hasNext()){
                T returnItem = pos.next.item;
                pos = pos.next;
                return returnItem;
            }else{
                throw new NoSuchElementException();
            }
        }
    }
}
