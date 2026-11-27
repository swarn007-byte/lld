import java.util.Deque;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;

public class Snake {
    private final Deque<Position> body;
    private final Set<Position> bodySet;

    public Snake(Position start) {
        this.body = new LinkedList<>();
        this.bodySet = new HashSet<>();
        body.offerFirst(start);
        bodySet.add(start);
    }

    public Position getHead() {
        return body.peekFirst();
    }

    public Position getTail() {
        return body.peekLast();
    }

    public boolean occupies(Position p) {
        return bodySet.contains(p);
    }

    public void addHead(Position p) {
        body.offerFirst(p);
        bodySet.add(p);
    }

    public Position removeTail() {
        Position tail = body.pollLast();
        if (tail != null) bodySet.remove(tail);
        return tail;
    }

    public int length() {
        return body.size();
    }

    public Deque<Position> getBody() {
        return body;
    }
}