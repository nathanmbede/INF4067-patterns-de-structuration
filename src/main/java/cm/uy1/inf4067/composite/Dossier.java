package cm.uy1.inf4067.composite;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Role « Composite » : un dossier stocke ses fils (fichiers et sous-dossiers), implemente leur
 * gestion et retransmet la requete decrire() a chacun d'eux.
 */
public class Dossier extends ElementSysteme {

    private final List<ElementSysteme> elements = new ArrayList<>();

    public Dossier(String nom) {
        super(nom, TypeElement.DOSSIER);
    }

    @Override
    protected void decrire(StringBuilder texte, int profondeur) {
        super.decrire(texte, profondeur);
        for (ElementSysteme element : elements) {
            element.decrire(texte, profondeur + 1);
        }
    }

    @Override
    public void ajouter(ElementSysteme element) {
        if (element == null) {
            throw new IllegalArgumentException("Element a ajouter manquant");
        }
        if (element == this || (element instanceof Dossier dossier && dossier.contient(this))) {
            throw new IllegalArgumentException("Impossible d'ajouter " + element.getNom()
                    + " dans " + getNom() + " : un dossier ne peut pas se contenir lui-meme");
        }
        elements.add(element);
    }

    @Override
    public void supprimer(ElementSysteme element) {
        if (!elements.remove(element)) {
            throw new IllegalArgumentException(element.getNom() + " n'est pas dans " + getNom());
        }
    }

    @Override
    public ElementSysteme getElement(int i) {
        if (i < 0 || i >= elements.size()) {
            throw new IndexOutOfBoundsException("Le dossier " + getNom() + " contient " + elements.size()
                    + " element(s) : pas d'element d'indice " + i);
        }
        return elements.get(i);
    }

    public int nombreElements() {
        return elements.size();
    }

    public List<ElementSysteme> getElements() {
        return Collections.unmodifiableList(elements);
    }

    /** Vrai si l'element se trouve dans ce dossier ou l'un de ses sous-dossiers. */
    public boolean contient(ElementSysteme element) {
        for (ElementSysteme e : elements) {
            if (e == element || (e instanceof Dossier d && d.contient(element))) {
                return true;
            }
        }
        return false;
    }
}
