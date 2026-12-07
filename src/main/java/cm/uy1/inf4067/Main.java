package cm.uy1.inf4067;

import cm.uy1.inf4067.adapter.exemple1.ServeurWeb;
import cm.uy1.inf4067.adapter.exemple2.Gestion;
import cm.uy1.inf4067.composite.ClientSystemeFichiers;

/** Execute les trois parties du devoir l'une apres l'autre. */
public class Main {

    public static void main(String[] args) {
        titre("ADAPTER - Exemple 1 : documents PDF du serveur web");
        ServeurWeb.main(args);

        titre("ADAPTER - Exemple 2 : pile Stack sur la liste DList");
        Gestion.main(args);

        titre("COMPOSITE - Systeme de fichiers");
        ClientSystemeFichiers.main(args);
    }

    private static void titre(String texte) {
        System.out.println();
        System.out.println("=".repeat(70));
        System.out.println(texte);
        System.out.println("=".repeat(70));
    }
}
