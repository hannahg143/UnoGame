import java.util.*;
import java.util.Collections;
import java.util.Stack; 
/**
 * Simulates the deck where cards are drawn from.
 * @author Jie Xia
 * @version 5/28/2024
 */

public class Deck { 
    private Stack<Card> cards; 

    /**
     * Constructor to add 108 cards to the deck randomly 
     */
    public Deck()
    {
        cards = new Stack<Card>(); 
        initializeDeck();
    }

    /**
     * Inserts 108 cards of different colors and types in a random order
     */
    private void initializeDeck() {
        //four kinds of colors
        ArrayList<Character> colors = new ArrayList<Character>();
        colors.add('R');
        colors.add('Y');
        colors.add('G');
        colors.add('B');

        //first insert ordered cards into a temporary Arraylist
        ArrayList<Card> tempDeck = new ArrayList<Card>(); 

        //for red, yellow, green, and blue cards
        for (Character color : colors) {
            //one 0 card
            tempDeck.add(new Card(color, false, 0, 0, false, false));
            //two of each 1-9 card
            for (int number = 1; number <= 9; number++) {
                Card normalCard = new Card(color, false, number, 0, false, false); // Initialize a normal card object
                tempDeck.add(normalCard); // Push the normal card onto the deck
                tempDeck.add(normalCard); // Push the normal card onto the deck
            }
            //add two sets of +2
            tempDeck.add(new Card(color, true, -1, 2, false, false));
            tempDeck.add(new Card(color, true, -1, 2, false, false));
            //add two sets of reverse
            tempDeck.add(new Card(color, true, -1, 0, true, false));
            tempDeck.add(new Card(color, true, -1, 0, true, false));
            //add two sets of skip
            tempDeck.add(new Card(color, true, -1, 0, false, true));
            tempDeck.add(new Card(color, true, -1, 0, false, true));
        }

        //adds wild cards (4 wild and 4 wild +4)
        for (int i = 0; i < 8; i++)
        {
            tempDeck.add(new Card('W', true, -1, (i < 4) ? 0: 4, false, false)); // Wild and Wild Daw Cards
        }
        
        // Shuffle the temporary card holder deck into a random order
        Collections.shuffle(tempDeck); 
        
        // Push the final shuffled cards onto the official cards stack 
        for (Card card: tempDeck)
        {
            cards.push(card); 
        }
    }
    

    /**
     * Returns size of the deck
     * @return size of deck
     */
    public int size()
    {
        return cards.size(); 
    }

    /**
     * Checks if the deck is empty 
     * @return true if deck is empty, false if otherwise
     */
    public boolean isEmpty()
    {
        return cards.isEmpty(); 

    }

    /**
     * Resets the deck by clearing and re-initializing it 
     */
    public void reset()
    {
        cards.clear(); 
        initializeDeck();
        shuffle(); 
    }

    /**
     * Draw a card from the deck 
     * @return card from the deck 
     */
    public Card draw()
    {
        if (isEmpty())
        {
            return null; 
        }

        return cards.pop(); 
    }

    /**
     * Shuffle the deck 
     */
    public void shuffle()
    {
        Collections.shuffle(cards); 
    }

    /**
     * Sees if a card is valid by checking the toString's
     * @param s String to compare
     * @return the Card found inside the deck, null if input is invalid
     */
    public Card findCard(String s) {
        //sees if the string s can be pinpointed to an actual valid card
        for (Card c : cards) {
            if (c.toString().toLowerCase().equals(s.toLowerCase())) {
                return c;
            }
        }
        return null;
    }

    /**
     * For testing, creates a string of all cards in the deck
     * @return all cards in deck
     */
    public String toString()
    {
        StringBuilder sb = new StringBuilder(); 
        sb.append("Deck: [\n"); 
        for (Card card: cards)
        {
            sb.append("\t").append(card.toString()).append("\n");
        }
        sb.append("]"); 
        return sb.toString();
    }
}
