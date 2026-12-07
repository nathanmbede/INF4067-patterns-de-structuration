package cm.uy1.inf4067.adapter.exemple1;

/**
 * Role "Adapte" : le composant logiciel trouve par les developpeurs pour produire des PDF.
 * On ne le modifie pas et on ne le recode pas : son interface (pdfFixeContenu, pdfPrepareAffichage...)
 * est incompatible avec l'interface Document attendue par le ServeurWeb.
 */
public class ComposantPdf {

    private String contenu;

    public void pdfFixeContenu(String contenu) {
        this.contenu = contenu;
        System.out.println("  [ComposantPdf] Contenu fixe : " + contenu);
    }

    public void pdfPrepareAffichage() {
        System.out.println("  [ComposantPdf] Preparation de l'affichage du PDF");
    }

    public void pdfRafraichir() {
        System.out.println("  [ComposantPdf] Rafraichissement du PDF : '" + contenu + "'");
    }

    public void pdfTermineAffichage() {
        System.out.println("  [ComposantPdf] Fin de l'affichage du PDF");
    }

    public void pdfEnvoieImprimante() {
        System.out.println("  [ComposantPdf] Envoi du PDF a l'imprimante : '" + contenu + "'");
    }
}
