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
        l.resize();
    }
}
