import tester.*;

interface IPredicate<T> {
    boolean apply(T t);
}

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

    void addAtHead(T frontData) {
        this.header.addAtHead(frontData);
    }

    T getHead() {
        return this.header.getHead();
    }

    void addAtTail(T tailData) {
        this.header.addAtTail(tailData);
    }

    void removeFromHead() {
        this.header.removeFromHead();
    }

    void removeFromTail() {
        this.header.removeFromTail();
    }

    ANode<T> find(IPredicate<T> pred) {
        return this.header.find(pred);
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

    public abstract void addAtHead(T frontData);

    public abstract T getHead();

    public abstract void addAtTail(T tailData);

    public abstract void removeFromHead();

    public abstract ANode<T> getNext();

    public abstract void removeFromTail();

    public abstract ANode<T> getPrev();

    public abstract ANode<T> find(IPredicate<T> pred);

    public abstract ANode<T> findHelper(IPredicate<T> pred);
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

    public void addAtHead(T frontData) {
        this.next.addAtHead(frontData);
    }

    public T getHead() {
        return this.next.getHead();
    }

    public void addAtTail(T tailData) {
        this.prev.addAtTail(tailData);
    }

    public void removeFromHead() {
        this.next = this.next.getNext();
    }

    public ANode<T> getNext() {
        return this.next;
    }

    public void removeFromTail() {
        this.prev = prev.getPrev();
    }

    public ANode<T> getPrev() {
        return this.prev;
    }

    public ANode<T> find(IPredicate<T> pred) {
        return this.next.findHelper(pred);
    }

    public ANode<T> findHelper(IPredicate<T> pred) {
        return this;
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

    public void addAtHead(T frontData) {
        this.data = frontData;
    }

    public T getHead() {
        return this.data;
    }

    public void addAtTail(T tailData) {
        this.data = tailData;
    }

    public ANode<T> getNext() {
        return this.next;
    }

    public void removeFromHead() {
        return;
    }

    public ANode<T> getPrev() {
        return this.prev;
    }

    public void removeFromTail() {
        return;
    }

    public ANode<T> find(IPredicate<T> pred) {
        if (pred.apply(this.data)) {
            return this;
        } else {
            return this.findHelper(pred);
        }
    }

    public ANode<T> findHelper(IPredicat<T> pred) {
        if (pred.apply(this.data)) {
            return this;
        } else {
            return this.next.findHelper(pred);
        }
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

    String addAtHead() {
        this.deque1.addAtHead("new Head");
        return this.deque1.getHead();
    }

    void testDeque(Tester t) {
        initData();
        t.checkExpect(this.deque1.size(), 4);
        t.checkExpect(this.addAtHead(), "new Head");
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