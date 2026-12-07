package cm.uy1.inf4067.composite;

/**
 * Role « Leaf » : un fichier ne contient pas d'autres elements. Il herite du comportement
 * elementaire de decrire() et refuse les operations de gestion des fils.
 */
public abstract class Fichier extends ElementSysteme {

    protected Fichier(String nom, TypeElement type) {
        super(nom, type);
    }
}
