package deque;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class ArrayDeque<T> implements Deque<T>,Iterable<T>{
    private int size;
    private T[] items;
    private int nextFirst;
    private int nextLast;

    public ArrayDeque() {
        items = (T[]) new Object[8];
        size = 0;
        nextFirst = 4;
        nextLast = 5;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public void addLast(T i) {
        if(size == items.length){
            resize(items.length * 2);
        }
        items[nextLast] = i;
        nextLast += 1;
        nextLast = nextLast % items.length;
        size += 1;
    }

    @Override
    public void addFirst(T i) {
        if(size == items.length){
            resize(items.length * 2);
        }
        items[nextFirst] = i;
        nextFirst -= 1;
        nextFirst = (nextFirst + items.length) % items.length;
        size += 1;
    }

    @Override
    public T removeFirst(){
        if(size == 0){
            return null;
        }
        nextFirst = (nextFirst + 1) % items.length;
        size -= 1;
        T del = items[nextFirst];
        items[nextFirst] = null;
        double UF = (double) size / items.length;
        if(UF < 0.25 && items.length > 8){
            resize(Math.max(size * 2, 8));
        }
        return del;
    }

    @Override
    public T removeLast(){
        if(size == 0){
            return null;
        }
        nextLast = (nextLast - 1 + items.length) % items.length;
        size -= 1;
        T del = items[nextLast];
        items[nextLast] = null;
        double UF = (double) size / items.length;
        if(UF < 0.25 && items.length > 8){
            resize(Math.max(size * 2, 8));
        }
        return del;
    }

    private void resize(int capacity) {
        T[] item = (T[]) new Object[capacity];
        for (int i = 0; i < size; i++) {
            item[i] = items[(nextFirst + i + 1) % items.length];
        }
        items = item;
        nextFirst = items.length - 1;
        nextLast = size;
    }

    @Override
    public T get(int index){
        if(index > size - 1 || index < 0){
            return null;
        }
        return items[(nextFirst + index + 1) % items.length];
    }

    @Override
    public void printDeque() {
        for (int i = 0; i < size; i++) {
            IO.print(get(i) + " ");
        }
        IO.println();
    }

    @Override
    public Iterator<T> iterator(){
        return new ArrayDequeIterator();
    }

    private class ArrayDequeIterator implements Iterator<T>{
        private int pos;

        public ArrayDequeIterator(){
            pos = 0;
        }

        @Override
        public boolean hasNext(){
            return pos < size;
        }

        @Override
        public T next() {
            if (hasNext()){
                T returnItem = get(pos);
                pos += 1;
                return returnItem;
            }else{
                throw new NoSuchElementException();
            }
        }
    }
}
