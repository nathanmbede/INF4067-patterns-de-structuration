package cm.uy1.inf4067.adapter.exemple1;

import java.util.List;

/**
 * Role « Client » : le serveur web du systeme de vente de vehicules en ligne.
 * Il ne connait que l'interface Document : il traite de la meme facon un document HTML
 * et un document PDF, sans savoir que ce dernier est produit par le ComposantPdf.
 */
public class ServeurWeb {

    public void genererDocument(Document document, String contenu) {
        document.setContenu(contenu);
        document.dessine();
        document.imprime();
    }

    public static void main(String[] args) {
        ServeurWeb serveur = new ServeurWeb();
        List<Document> documents = List.of(new DocumentHtml(), new DocumentPdf());
        String[] contenus = { "Facture no 2026-118 : Toyota Corolla, 12 500 000 FCFA",
                "Bon de livraison no BL-0457 : Toyota Corolla" };

        for (int i = 0; i < documents.size(); i++) {
            Document document = documents.get(i);
            System.out.println("Generation d'un " + document.getClass().getSimpleName() + " :");
            serveur.genererDocument(document, contenus[i]);
            System.out.println();
        }
    }
}
