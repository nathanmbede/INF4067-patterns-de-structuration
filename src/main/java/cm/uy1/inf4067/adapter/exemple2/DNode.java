package cm.uy1.inf4067.adapter.exemple2;

/** Noeud d'une liste doublement chainee. */
public class DNode {

    Object element;
    DNode previous;
    DNode next;

    DNode(Object element, DNode previous, DNode next) {
        this.element = element;
        this.previous = previous;
        this.next = next;
    }

    public Object getElement() {
        return element;
    }

    public DNode getNext() {
        return next;
    }

    public DNode getPrevious() {
        return previous;
    }
}
