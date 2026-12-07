package cm.uy1.inf4067.adapter.exemple1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

class DocumentPdfTest {

    /** Composant espion : enregistre les appels recus de l'adaptateur. */
    static class ComposantPdfEspion extends ComposantPdf {
        final List<String> appels = new ArrayList<>();

        @Override public void pdfFixeContenu(String contenu) { appels.add("pdfFixeContenu:" + contenu); }
        @Override public void pdfPrepareAffichage() { appels.add("pdfPrepareAffichage"); }
        @Override public void pdfRafraichir() { appels.add("pdfRafraichir"); }
        @Override public void pdfTermineAffichage() { appels.add("pdfTermineAffichage"); }
        @Override public void pdfEnvoieImprimante() { appels.add("pdfEnvoieImprimante"); }
    }

    @Test
    void leServeurWebPiloteLeComposantPdfATraversLInterfaceDocument() {
        ComposantPdfEspion composant = new ComposantPdfEspion();

        new ServeurWeb().genererDocument(new DocumentPdf(composant), "Facture 118");

        assertEquals(List.of("pdfFixeContenu:Facture 118", "pdfPrepareAffichage", "pdfRafraichir",
                "pdfTermineAffichage", "pdfEnvoieImprimante"), composant.appels);
    }
}
