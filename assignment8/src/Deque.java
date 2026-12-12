import tester.*;

class Deque<T> {
    ANode<T> header;

    Deque() {
        this.header = new Sentinal<T>();
    }

    Deque(Sentinal<T> sen) {
        this.header = sen;
    }

    // counts the number of nodes in a list Deque,
    int size() {
        return this.header.size();
    }
}

abstract class ANode<T> {
    ANode<T> next;
    ANode<T> prev;

    ANode(ANode<T> next, ANode<T> prev) {
        this.next = next;
        this.prev = prev;
    }

    public void updateNext(ANode<T> newNext) {
        this.next = newNext;
    }

    public void updatePrev(ANode<T> newPrev) {
        this.prev = newPrev;
    }

    public abstract int size();

    public abstract int sizeHelper(int acc);
}

class Sentinal<T> extends ANode<T> {

    Sentinal() {
        super(null, null);
        this.updateNext(this);
        this.updatePrev(this);
    }

    public int size() {
        return this.next.sizeHelper(0);
    }

    public int sizeHelper(int acc) {
        return acc;
    }
}

class Node<T> extends ANode<T> {
    T data;

    Node(T data) {
        this.data = data;
        super(null, null);
    }

    Node(T data, ANode<T> next, ANode<T> prev) {
        this.data = data;
        super(next, prev);

        if (next == null || prev == null) {
            throw new IllegalArgumentException("Nither next nor prev Nodes can be null");
        } else {
            next.updatePrev(this);
            prev.updateNext(this);
        }
    }

    public int size() {
        return 1;
    }

    public int sizeHelper(int acc) {
        return this.next.sizeHelper(acc + 1);
    }

}

class ExamplesDeque {
    Deque<String> deque1;

    void initData() {
        Sentinal<String> sentinal = new Sentinal<String>();

        ANode<String> node1 = new Node<String>("abc", sentinal, sentinal);
        ANode<String> node2 = new Node<String>("bcd", sentinal, node1);
        ANode<String> node3 = new Node<String>("cde", sentinal, node2);
        ANode<String> node4 = new Node<String>("def", sentinal, node3);

        this.deque1 = new Deque<String>(sentinal);

    }

    void testMethod(Tester t) {
        initData();

        t.checkExpect(this.deque1.size(), 4);
    }

    public static void main(String[] args) {
        // ============================================================
        // DEBUG MODE: use this when you want to set a breakpoint and
        // step through a specific method. Tester.runReport is NOT used
        // here, so there's no 60ms watchdog timeout to fight with the
        // debugger -- you can pause for as long as you want.
        //
        // To use it: comment out the "NORMAL MODE" line below, uncomment
        // this block, edit the method call to whatever you're currently
        // debugging, put your breakpoint inside that method, then hit
        // Debug (F5) on this file/config.
        // ------------------------------------------------------------
        // ExamplesDeque ex = new ExamplesDeque();
        // ex.initData();
        // System.out.println(result);
        // ============================================================

        // NORMAL MODE: runs the full test suite (has the 60ms timeout,
        // fine for a plain run, awkward if you're paused at a breakpoint)
        Tester.runReport(new ExamplesDeque(), false, false);
    }
}