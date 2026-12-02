package deque;

public class ArrayDeque {
    private int size;
    private int[] items;
    private int nextFirst;
    private int nextLast;

    public ArrayDeque() {
        items = new int[8];
        size = 0;
        nextFirst = 4;
        nextLast = 5;
    }

    public int size() {
        return size;
    }

    public void addLast(int i) {
        if(size == items.length){
            resize(items.length * 2);
        }
        items[nextLast] = i;
        nextLast += 1;
        nextLast = nextLast % items.length;
        size += 1;
    }

    public void addFirst(int i) {
        if(size == items.length){
            resize(items.length * 2);
        }
        items[nextFirst] = i;
        nextFirst -= 1;
        nextFirst = (nextFirst + items.length) % items.length;
        size += 1;
    }

    public Integer removeFirst(){
        double UF = (double) (size - 1) / items.length;
        if(UF < 0.25){
            resize(Math.max(8, size * 4));
            return items[nextFirst+1];
            }
        nextLast += 1;
    }


    public void resize(int capacity) {
        int[] item = new int[capacity];
        for (int i = 0; i < size; i++) {
            item[i] = items[(nextFirst + i + 1) % items.length];
        }
        items = item;
        nextFirst = items.length - 1;
        nextLast = size;
    }


}

