package cm.uy1.inf4067.adapter.exemple2;

import java.util.NoSuchElementException;

/**
 * Role « Adapte » : liste doublement chainee existante, avec l'interface donnee dans le support
 * (insert, remove, insertHead, insertTail, removeHead, removeTail, getHead, getTail).
 * Elle n'est pas modifiee pour etre utilisee comme pile.
 */
public class DList {

    private DNode head;
    private DNode tail;
    private int size;

    /** Insere l'element o juste apres le noeud pos (en tete si pos est null). */
    public void insert(DNode pos, Object o) {
        if (pos == null) {
            insertHead(o);
            return;
        }
        DNode node = new DNode(o, pos, pos.next);
        if (pos.next == null) {
            tail = node;
        } else {
            pos.next.previous = node;
        }
        pos.next = node;
        size++;
    }

    /** Retire le noeud pos de la liste. */
    public void remove(DNode pos) {
        if (pos.previous == null) {
            head = pos.next;
        } else {
            pos.previous.next = pos.next;
        }
        if (pos.next == null) {
            tail = pos.previous;
        } else {
            pos.next.previous = pos.previous;
        }
        pos.previous = null;
        pos.next = null;
        size--;
    }

    public void insertHead(Object o) {
        DNode node = new DNode(o, null, head);
        if (head == null) {
            tail = node;
        } else {
            head.previous = node;
        }
        head = node;
        size++;
    }

    public void insertTail(Object o) {
        if (tail == null) {
            insertHead(o);
        } else {
            insert(tail, o);
        }
    }

    public Object removeHead() {
        DNode node = requireNode(head);
        remove(node);
        return node.element;
    }

    public Object removeTail() {
        DNode node = requireNode(tail);
        remove(node);
        return node.element;
    }

    public Object getHead() {
        return requireNode(head).element;
    }

    public Object getTail() {
        return requireNode(tail).element;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public String toString() {
        StringBuilder text = new StringBuilder("[");
        for (DNode n = head; n != null; n = n.next) {
            text.append(n.element).append(n.next == null ? "" : " <-> ");
        }
        return text.append("]").toString();
    }

    private static DNode requireNode(DNode node) {
        if (node == null) {
            throw new NoSuchElementException("La liste est vide");
        }
        return node;
    }
}
