package deque;

public class ArrayDeque<T> {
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

    public int size() {
        return size;
    }

    public void addLast(T i) {
        if(size == items.length){
            resize(items.length * 2);
        }
        items[nextLast] = i;
        nextLast += 1;
        nextLast = nextLast % items.length;
        size += 1;
    }

    public void addFirst(T i) {
        if(size == items.length){
            resize(items.length * 2);
        }
        items[nextFirst] = i;
        nextFirst -= 1;
        nextFirst = (nextFirst + items.length) % items.length;
        size += 1;
    }

    public T removeFirst(){
        if(size == 0){
            return null;
        }
        nextFirst = (nextFirst + 1) % items.length;
        size -= 1;
        T del = items[nextFirst];
        items[nextFirst] = null;
        double UF = (double) size / items.length;
        if(UF < 0.25){
            resize(Math.max(size * 2, 8));
        }
        return del;
    }

    public T removeLast(){
        if(size == 0){
            return null;
        }
        nextLast = (nextLast - 1 + items.length) % items.length;
        size -= 1;
        T del = items[nextLast];
        items[nextFirst] = null;
        double UF = (double) size / items.length;
        if(UF < 0.25){
            resize(Math.max(size * 2, 8));
        }
        return del;
    }

    public void resize(int capacity) {
        T[] item = (T[]) new Object[capacity];
        for (int i = 0; i < size; i++) {
            item[i] = items[(nextFirst + i + 1) % items.length];
        }
        items = item;
        nextFirst = items.length - 1;
        nextLast = size;
    }

    public T get(int index){
        if(index > size - 1 || index < 0){
            return null;
        }
        return items[(nextFirst + index + 1) % items.length];
    }

    public void printDeque(){
        for(int i = 0; i < size; i++){
            IO.print(get(i)+" ");
        }
        IO.println();
    }

    public boolean isEmpty(){
        return size == 0;
    }

}

