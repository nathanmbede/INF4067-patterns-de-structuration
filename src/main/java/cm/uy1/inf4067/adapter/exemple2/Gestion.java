package cm.uy1.inf4067.adapter.exemple2;

/**
 * Role « Client » : classe qui sait manipuler les piles (interface Stack).
 * Elle utilise une DList grace a l'adaptateur DListImpStack, sans que DList soit modifiee.
 */
public class Gestion {

    private final Stack pile;

    public Gestion(Stack pile) {
        this.pile = pile;
    }

    /** Inverse une chaine en empilant puis depilant ses caracteres. */
    public String inverser(String texte) {
        for (char c : texte.toCharArray()) {
            pile.push(c);
        }
        StringBuilder resultat = new StringBuilder();
        while (!pile.isEmpty()) {
            resultat.append(pile.pop());
        }
        return resultat.toString();
    }

    /** Verifie qu'une expression est bien parenthesee : (), [] et {}. */
    public boolean estBienParenthesee(String expression) {
        while (!pile.isEmpty()) {
            pile.pop();
        }
        for (char c : expression.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                pile.push(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if (pile.isEmpty() || (char) pile.pop() != ouvrante(c)) {
                    return false;
                }
            }
        }
        return pile.isEmpty();
    }

    private static char ouvrante(char fermante) {
        return fermante == ')' ? '(' : fermante == ']' ? '[' : '{';
    }

    public static void main(String[] args) {
        DListImpStack pile = new DListImpStack();
        Gestion gestion = new Gestion(pile);

        pile.push("A");
        pile.push("B");
        pile.push("C");
        System.out.println("Pile apres push A, B, C (vue comme liste) : " + pile);
        System.out.println("top() = " + pile.top());
        System.out.println("pop() = " + pile.pop() + ", puis pop() = " + pile.pop());
        System.out.println("Pile restante : " + pile);
        pile.pop();

        System.out.println();
        System.out.println("inverser(\"design patterns\") = " + gestion.inverser("design patterns"));
        System.out.println("estBienParenthesee(\"{a * [b + (c - d)]}\") = " + gestion.estBienParenthesee("{a * [b + (c - d)]}"));
        System.out.println("estBienParenthesee(\"(a + b]\") = " + gestion.estBienParenthesee("(a + b]"));
    }
}
