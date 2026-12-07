package cm.uy1.inf4067.composite;

/** Les trois types d'elements connus du systeme de fichiers. */
public enum TypeElement {
    TXT("txt"),
    PDF("pdf"),
    DOSSIER("dossier");

    private final String libelle;

    TypeElement(String libelle) {
        this.libelle = libelle;
    }

    public String libelle() {
        return libelle;
    }
}
