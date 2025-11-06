import java.util.*;
/**
 * Represents a player participating in the game of Uno
 * @author Vrishank Chandrasekhar
 * @version 5/28/24
 */
public class Player {
    private int id;
    private String name;
    private ArrayList<Card> hand;
    private Deck deck;
    private Pile pile;

    /**
     * Creates a player and initializes its hand
     * @param id player's id
     * @param name player's name
     * @param d deck to draw from during this game
     * @param p pile to put cards into
     * 
     */
    public Player(int id, String name, Deck d, Pile p) {
        this.id = id;
        this.name = name;
        this.hand = new ArrayList<>();
        this.deck = d;
        this.pile = p;
        initializeHand();
    }

    /**
     * Initializes player's hand with seven cards
     */
    private void initializeHand() {
        for (int i = 0; i < 7; i++) {
            drawCard();
        }
    }
    
    /** 
     * Calls deck's draw method and adds card to hand
     */
    public void drawCard() {
        hand.add(deck.draw());
    }

    /**
     * Plays a card from player's hand
     * @param card card to play
     */
    public void playCard(Card card) {
        Card play = null;
        //sees if a copy of the card argument exists in the user's hand and plays it
        for (Card c : hand) {
            if (c.equals(card)) {
                play = c;
            }
        }
        hand.remove(play);
        pile.placeCard(play);
    }

    /**
     * Returns number of cards in hand
     * @return size of hand
     */
    public int size() {
        return hand.size();
    }

    /**
     * Returns name of player
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns id of player
     * @return id
     */
    public int getId() {
        return id;
    }

    /**
     * Returns if the player's hand is empty
     * @return true if size of hand is zero
     */
    public boolean isHandEmpty() {
        return hand.isEmpty();
    }

    /**
     * Returns deck of player
     * @return deck
     */
    public Deck getDeck() {
        return deck;
    }

    /**
     * Returns pile of player
     * @return pile
     */
    public Pile getPile() {
        return pile;
    }

    /**
     * Creates a string of all cards in a user's hand or "none" if the hand is empty
     * @return all cards in hand
     */
    public String toString() {
        if (hand.isEmpty()) return "none";
        String s = "";
        for (Card c : hand) {
            s += c.toString() + ", ";
        }
        s = s.substring(0, s.length() - 2);
        return s;
    }

    /**
     * Removes all cards in hand and re-deals cards
     */
    public void resetHand() {
        while (hand.size() > 0) {
            hand.remove(0);
        }
        initializeHand();
    }
}
