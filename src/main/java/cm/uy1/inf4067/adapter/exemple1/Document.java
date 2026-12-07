package cm.uy1.inf4067.adapter.exemple1;

/**
 * Role « Interface » (cible) du patron Adapter : c'est l'interface que le ServeurWeb
 * (le client) connait et utilise pour manipuler n'importe quel document.
 */
public interface Document {

    void setContenu(String contenu);

    void dessine();

    void imprime();
}
