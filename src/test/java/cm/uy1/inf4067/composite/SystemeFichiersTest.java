package cm.uy1.inf4067.composite;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class SystemeFichiersTest {

    private static final String NL = System.lineSeparator();

    @Test
    void unDossierDecritTousLesElementsQuIlContient() {
        ElementSysteme racine = new Dossier("racine");
        ElementSysteme sous = new Dossier("sous");
        racine.ajouter(new FichierTxt("a.txt"));
        racine.ajouter(sous);
        sous.ajouter(new FichierPdf("b.pdf"));

        assertEquals("racine (dossier)" + NL
                + "    a.txt (txt)" + NL
                + "    sous (dossier)" + NL
                + "        b.pdf (pdf)" + NL, racine.description());
    }

    @Test
    void ajouterSupprimerEtObtenirLeIemeElement() {
        Dossier dossier = new Dossier("d");
        ElementSysteme a = new FichierTxt("a.txt");
        ElementSysteme b = new FichierPdf("b.pdf");
        dossier.ajouter(a);
        dossier.ajouter(b);

        assertSame(b, dossier.getElement(1));
        dossier.supprimer(a);
        assertSame(b, dossier.getElement(0));
        assertEquals(1, dossier.nombreElements());
        assertThrows(IndexOutOfBoundsException.class, () -> dossier.getElement(1));
        assertThrows(IllegalArgumentException.class, () -> dossier.supprimer(a));
    }

    @Test
    void unFichierNeContientPasDAutresElements() {
        ElementSysteme fichier = new FichierTxt("a.txt");

        assertEquals("a.txt (txt)" + NL, fichier.description());
        assertThrows(UnsupportedOperationException.class, () -> fichier.ajouter(new FichierPdf("b.pdf")));
        assertThrows(UnsupportedOperationException.class, () -> fichier.supprimer(fichier));
        assertThrows(UnsupportedOperationException.class, () -> fichier.getElement(0));
    }

    @Test
    void unDossierNePeutPasSeContenirLuiMeme() {
        Dossier parent = new Dossier("parent");
        Dossier enfant = new Dossier("enfant");
        parent.ajouter(enfant);

        assertThrows(IllegalArgumentException.class, () -> parent.ajouter(parent));
        assertThrows(IllegalArgumentException.class, () -> enfant.ajouter(parent));
    }
}
