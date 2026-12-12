class Deque<T> {
    ANode<T> header;

    Deque() {
        this.header = new Sentinal<T>();
    }

    Deque(Sentinal<T> sen) {
        this.header = sen;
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
}

class Node<T> extends ANode<T> {
    T data;

    Node(T data) {
        this.data = data;
        super(null, null);
    }

    Node(ANode<T> next, ANode<T> prev, T data) {
        this.data = data;
        super(next, prev);

        if (next == null || prev == null) {
            throw new IllegalArgumentException("Nither next nor prev Nodes can be null");
        } else {
            next.updatePrev(this);
            prev.updateNext(this);
        }
    }

}

class Sentinal<T> extends ANode<T> {

    Sentinal() {
        super(new Sentinal<T>(), new Sentinal<T>());
    }
}