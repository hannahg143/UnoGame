import java.util.*;
/**
 * Represents a pile of Cards that have already been played
 * @author Hannah Guan
 * @version 5/28/24
 */
public class Pile {
    private Stack<Card> pile;
    private int addCount;
    private boolean skip;
    
    /**
     * Initializes an empty pile of cards
     */
    public Pile() {
        pile = new Stack<Card>();
        addCount = 0;
        skip = false;
    }

    /**
     * Returns the Card at the top of the pile
     * @return top card
     */
    public Card getTop() {
        if (pile.isEmpty()) {
            return null;
        }
        return pile.peek();
    }

    /**
     * Called after player successfully plays a Card
     * Places a Card at the top of the pile
     * @param c Card that was played
     */
    public void placeCard(Card c) {
        pile.push(c);
        skip = c.getSkip();
        addCount += c.getAdd();
    }

    /**
     * Changes if the next user should be skipped or not
     * @param b boolean to set skip into
     */
    public void setSkip(boolean b) {
        skip = b;
    }

    /**
     * Returns if the next user should be skipped
     * @return if the next user should be skipped
     */
    public boolean getSkip() {
        return skip;
    }

    /**
     * Returns the addCount of the pile
     * @return addCount
     */
    public int getAdd() {
        return addCount;
    }

    /**
     * Resets the pile to be empty
     */
    public void reset() {
        pile.clear();
        addCount = 0;
        skip = false;
    }
    
    /**
     * Prints the top card on the pile
     */
    public String toString() {
        return getTop().toString();
    }
    
    /**
     * Resets the addCount
     */
    public void setAdd() {
        addCount = 0;
    }
}