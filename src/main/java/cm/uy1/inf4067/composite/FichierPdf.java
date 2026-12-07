package cm.uy1.inf4067.composite;

/** Feuille concrete : fichier PDF. */
public class FichierPdf extends Fichier {

    public FichierPdf(String nom) {
        super(nom, TypeElement.PDF);
    }
}
