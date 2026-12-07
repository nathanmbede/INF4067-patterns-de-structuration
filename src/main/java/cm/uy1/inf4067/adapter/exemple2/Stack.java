package cm.uy1.inf4067.adapter.exemple2;

/** Role « Interface » (cible) : interface de manipulation des piles connue de la classe Gestion. */
public interface Stack {

    void push(Object o);

    Object pop();

    Object top();

    /** Ajout pratique pour le client : la pile est-elle vide ? */
    boolean isEmpty();
}
