/**
 * Represents a single card in the game of Uno
 * @author Vrishank Chandrasekhar
 * @version 5/28/24
 */
public class Card {
    
    // private fields
    private char color;
    private boolean special;
    private int number;
    private int add;
    private boolean reverse;
    private boolean skip;
    
    /**
     * Creates a card object with the specified attributes
     * @param color color of card
     * @param special special card status
     * @param number number on card
     * @param add number of cards next user has to add if card is played
     * @param reverse whether or not the card is a reverse card
     * @param skip whether or not the card is a skip card
     *
    */
    public Card(char color, boolean special, int number, int add, boolean reverse, boolean skip) {
        this.color = color;
        this.special = special;
        this.number = number;
        this.add = add;
        this.skip = skip;
        this.reverse = reverse;
        
    }
    
    /**
     * Returns a string version of the card
     * @return a string summarizing the card
    */
    public String toString() {
        StringBuilder sb = new StringBuilder();
        //special cards
        if (special) {
            //wild cards
            if (!reverse && !skip && add != 2) {
                if (add != 0) {
                    sb.append("WILD +4");
                }
                else {
                    sb.append("WILD");
                }
            } 
            //reverse cards
            else if (reverse) {
                if (color == 'R') {
                    sb.append("RED REVERSE");
                }
                else if (color == 'G') {
                    sb.append("GREEN REVERSE");
                }
                else if (color == 'B') {
                    sb.append("BLUE REVERSE");
                }
                else {
                    sb.append("YELLOW REVERSE");
                }
            }
            //skip cards
            else if (skip) {
                if (color == 'R') {
                    sb.append("RED SKIP");
                }
                else if (color == 'G') {
                    sb.append("GREEN SKIP");
                }
                else if (color == 'B') {
                    sb.append("BLUE SKIP");
                }
                else {
                    sb.append("YELLOW SKIP");
                }
            }
            //+2 cards
            else {
                if (color == 'R') {
                    sb.append("RED +2");
                }
                else if (color == 'G') {
                    sb.append("GREEN +2");
                }
                else if (color == 'B') {
                    sb.append("BLUE +2");
                }
                else {
                    sb.append("YELLOW +2");
                }
            }
        }
        //normal number cards
        else {
            if (color == 'R') {
                sb.append("RED ");
            }
            else if (color == 'G') {
                sb.append("GREEN ");
            }
            else if (color == 'B') {
                sb.append("BLUE ");
            }
            else {
                sb.append("YELLOW ");
            }
            sb.append(number);
        }

        return sb.toString();
    }

    /**
     * Identifies color of card
     * @return character of color
    */
    public char getColor() {
        return color;
    }
    
    /**
     * Identifies if card is special or not
     * @return special status (true if it is special, false if not)
    */
    public boolean getSpecial() {
        return special;
    }

    /**
     * Returns the number on the card
     * @return number - the number on the card at hand
    */
    public int getNumber() {
        return number;
    }
    
    /**
     * Returns the number of additional cards to be taken from the deck
     * @return add - the number of additional cards to be taken from the deck
    */
    public int getAdd() {
        return add;
    }
    
    /**
     * Returns whether or not the card is a reverse card
     * @return reverse - the reverse status of the card
    */
    public boolean getReverse() {
        return reverse;
    }
    
    /**
     * Returns whether or not the card is a skip card
     * @return skip - the skip status of the card (true if it is a skip card, false if not)
    */
    public boolean getSkip() {
        return skip;
    }
    
    /**
     * Sets the color of the card
     * @param c - the character representation of the color the card should be
    */
    public void setColor(char c) {
        color = c;
    }
    
    /**
     * Checks if two cards are equal to each other
     * @param other - the other Card to compare the Card object to
     * @return x - the status of whether or not the cards match (true if they do, false if they do not)
    */
    public boolean equals(Object other) {
        Card otherCard = (Card) other;
        boolean x = true;
        if (this.getColor() != otherCard.getColor()) x = false;
        if (this.getSpecial() != otherCard.getSpecial()) x = false;
        if (this.getNumber() != otherCard.getNumber()) x = false;
        if (this.getAdd() != otherCard.getAdd()) x = false;
        if (this.getReverse() != otherCard.getReverse()) x = false;
        if (this.getSkip() != otherCard.getSkip()) x = false;
        return x;
    }
}
