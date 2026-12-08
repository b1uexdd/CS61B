package deque;

import org.junit.Test;

import java.util.Optional;

import static java.awt.Color.orange;
import static org.junit.Assert.*;

public class ArrayListDequeTest {
    @Test
    public void TestResize(){
        ArrayDeque l = new ArrayDeque();
        l.addFirst(3);
        l.addFirst(5);
        l.addLast(7);
        l.addFirst(9);
        l.addLast(5);
        l.addFirst(8);
        l.addLast(6);
        l.addFirst(7);
        l.addFirst(6);
        l.addLast(10);
        l.addFirst(5);
        l.addFirst(4);
        assertEquals(12, l.size());
        int delFirst = l.removeFirst();
        assertEquals(4, delFirst);
        int delLast = l.removeLast();
        assertEquals(10, delLast);
        int First = l.get(0);
        assertEquals(5, First);
    }
}
