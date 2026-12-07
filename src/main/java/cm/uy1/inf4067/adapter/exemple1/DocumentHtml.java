package cm.uy1.inf4067.adapter.exemple1;

/** Implementation existante : documents HTML directement imprimables. */
public class DocumentHtml implements Document {

    private String contenu;

    @Override
    public void setContenu(String contenu) {
        this.contenu = contenu;
    }

    @Override
    public void dessine() {
        System.out.println("  [HTML] Affichage de la page : <html><body>" + contenu + "</body></html>");
    }

    @Override
    public void imprime() {
        System.out.println("  [HTML] Impression du document HTML : " + contenu);
    }
}
