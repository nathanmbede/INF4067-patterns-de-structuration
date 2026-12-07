package cm.uy1.inf4067.adapter.exemple1;

/**
 * Role « Adaptateur » : implemente l'interface Document attendue par le ServeurWeb
 * en deleguant le travail au ComposantPdf (association outilPdf, multiplicite 1).
 * C'est un adaptateur d'objet : il utilise le composant par composition, sans en heriter.
 */
public class DocumentPdf implements Document {

    private final ComposantPdf outilPdf;

    public DocumentPdf() {
        this(new ComposantPdf());
    }

    public DocumentPdf(ComposantPdf outilPdf) {
        this.outilPdf = outilPdf;
    }

    @Override
    public void setContenu(String contenu) {
        outilPdf.pdfFixeContenu(contenu);
    }

    /** Une operation de l'interface cible peut correspondre a plusieurs operations de l'adapte. */
    @Override
    public void dessine() {
        outilPdf.pdfPrepareAffichage();
        outilPdf.pdfRafraichir();
        outilPdf.pdfTermineAffichage();
    }

    @Override
    public void imprime() {
        outilPdf.pdfEnvoieImprimante();
    }
}
