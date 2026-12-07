package cm.uy1.inf4067.composite;

/**
 * Role « Component » du patron Composite : interface commune a tous les elements du systeme
 * de fichiers (fichiers et dossiers), caracterises par un nom et un type.
 *
 * Les operations de gestion des fils (ajouter, supprimer, getElement) sont declarees ici, avec un
 * comportement par defaut, pour que le client manipule tous les elements de la meme maniere
 * (transparence). Une feuille refuse ces operations.
 */
public abstract class ElementSysteme {

    private final String nom;
    private final TypeElement type;

    protected ElementSysteme(String nom, TypeElement type) {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Un element doit avoir un nom");
        }
        this.nom = nom;
        this.type = type;
    }

    public String getNom() {
        return nom;
    }

    public TypeElement getType() {
        return type;
    }

    /** Affiche le nom et le type de l'element (un dossier affiche aussi son contenu). */
    public void decrire() {
        System.out.print(description());
    }

    /** Texte affiche par decrire(), utile aussi pour les tests. */
    public String description() {
        StringBuilder texte = new StringBuilder();
        decrire(texte, 0);
        return texte.toString();
    }

    /** Ecrit la description de l'element avec le retrait correspondant a sa profondeur. */
    protected void decrire(StringBuilder texte, int profondeur) {
        texte.append("    ".repeat(profondeur))
                .append(nom).append(" (").append(type.libelle()).append(")")
                .append(System.lineSeparator());
    }

    /** Ajoute un element a celui-ci. Par defaut : refuse (cas d'une feuille). */
    public void ajouter(ElementSysteme element) {
        throw new UnsupportedOperationException(refus("d'ajouter un element"));
    }

    /** Supprime un element de celui-ci. Par defaut : refuse (cas d'une feuille). */
    public void supprimer(ElementSysteme element) {
        throw new UnsupportedOperationException(refus("de supprimer un element"));
    }

    /** Renvoie le i-eme element contenu (a partir de 0). Par defaut : refuse (cas d'une feuille). */
    public ElementSysteme getElement(int i) {
        throw new UnsupportedOperationException(refus("d'obtenir un element"));
    }

    private String refus(String action) {
        return "Impossible " + action + " dans " + nom + " : un fichier " + type.libelle()
                + " ne contient pas d'autres elements";
    }
}
