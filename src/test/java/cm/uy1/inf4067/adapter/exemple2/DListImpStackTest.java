package cm.uy1.inf4067.adapter.exemple2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.NoSuchElementException;

import org.junit.jupiter.api.Test;

class DListImpStackTest {

    @Test
    void laPileRespecteLOrdreDernierEntrePremierSorti() {
        Stack pile = new DListImpStack();
        pile.push(1);
        pile.push(2);
        pile.push(3);

        assertEquals(3, pile.top());
        assertEquals(3, pile.pop());
        assertEquals(2, pile.pop());
        assertEquals(1, pile.pop());
        assertTrue(pile.isEmpty());
        assertThrows(NoSuchElementException.class, pile::pop);
    }

    @Test
    void laListeAdapteeResteUtilisableCommeListe() {
        DListImpStack pile = new DListImpStack();
        pile.push("b");
        pile.insertHead("a");

        assertEquals("[a <-> b]", pile.toString());
        assertEquals("a", pile.getHead());
        assertEquals("b", pile.top());
    }

    @Test
    void gestionUtiliseLaPileSansConnaitreDList() {
        Gestion gestion = new Gestion(new DListImpStack());

        assertEquals("olleh", gestion.inverser("hello"));
        assertTrue(gestion.estBienParenthesee("{[()()]}"));
        assertFalse(gestion.estBienParenthesee("(]"));
        assertFalse(gestion.estBienParenthesee("(("));
    }
}
