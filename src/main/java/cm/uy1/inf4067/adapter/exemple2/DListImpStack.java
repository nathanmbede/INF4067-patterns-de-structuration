package cm.uy1.inf4067.adapter.exemple2;

/**
 * Role « Adaptateur » : adapte la classe DList a l'interface de pile Stack.
 * C'est un adaptateur de classe (solution du support) : il herite de DList et implemente Stack.
 * Le sommet de la pile est la queue de la liste.
 */
public class DListImpStack extends DList implements Stack {

    @Override
    public void push(Object o) {
        insertTail(o);
    }

    @Override
    public Object pop() {
        return removeTail();
    }

    @Override
    public Object top() {
        return getTail();
    }

    // isEmpty() est deja fourni par DList : l'heritage satisfait directement l'interface Stack.
}
