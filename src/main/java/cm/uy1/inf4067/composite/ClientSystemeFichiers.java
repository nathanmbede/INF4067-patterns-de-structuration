package cm.uy1.inf4067.composite;

/**
 * Role « Client » : construit une arborescence et la manipule uniquement a travers
 * l'interface ElementSysteme, sans distinguer fichiers et dossiers.
 */
public class ClientSystemeFichiers {

    public static void main(String[] args) {
        ElementSysteme racine = new Dossier("INF4067");
        ElementSysteme cours = new Dossier("Cours");
        ElementSysteme tp = new Dossier("TP");
        ElementSysteme adapter = new Dossier("Adapter");

        racine.ajouter(cours);
        racine.ajouter(tp);
        racine.ajouter(new FichierTxt("lisez-moi.txt"));

        cours.ajouter(new FichierPdf("Support_4_Patterns_de_Structuration.pdf"));
        cours.ajouter(new FichierTxt("notes.txt"));

        tp.ajouter(adapter);
        adapter.ajouter(new FichierTxt("exemple1.txt"));
        adapter.ajouter(new FichierTxt("exemple2.txt"));
        tp.ajouter(new FichierPdf("enonce_composite.pdf"));

        System.out.println("1. decrire() sur le dossier racine (le dossier decrit tout son contenu) :");
        racine.decrire();

        System.out.println();
        System.out.println("2. decrire() sur une feuille (meme appel, traitement direct) :");
        ElementSysteme support = cours.getElement(0);
        support.decrire();

        System.out.println();
        System.out.println("3. getElement(1) de la racine : " + racine.getElement(1).getNom());

        System.out.println();
        System.out.println("4. supprimer(notes.txt) du dossier Cours :");
        cours.supprimer(cours.getElement(1));
        cours.decrire();

        System.out.println();
        System.out.println("5. ajouter() sur un fichier est refuse :");
        try {
            support.ajouter(new FichierTxt("intrus.txt"));
        } catch (UnsupportedOperationException e) {
            System.out.println("   " + e.getMessage());
        }
    }
}
