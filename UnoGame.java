import java.util.*;
import java.util.concurrent.TimeUnit;
/**
 * Functional variation of the game of Uno
 * Allows user to take turns playing their cards until one of them wins
 * @author Hannah Guan
 * @version 5/28/24
 */
public class UnoGame {
    private ArrayList<Player> players;
    private Deck deck;
    private Pile pile;
    private Scanner in;
    private volatile boolean unoCalled;
    private volatile boolean unoCorrect;

    /**
     * Constructs a new instance of UnoGame
     * Intializes the game by creating a scanner that handles user input 
     * Initializes the deck, pile, player list, and adds players to the game
     */
    public UnoGame() {
        in = new Scanner(System.in);
        deck = new Deck();
        pile = new Pile();
        players = new ArrayList<Player>();
        intro();
    }

    /**
     * Starting message/menu for user
     */
    public void intro() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
        System.out.println("Welcome to Uno Game!");
        System.out.println("Enter 'rules' to view the rules and 'play' to start the game");
        String s = in.nextLine();
        //error handling
        while (!s.toLowerCase().equals("rules") && !s.toLowerCase().equals("play")) {
            System.out.println("Invalid input, please try again.");
            s = in.nextLine();
        }

        if (s.toLowerCase().equals("play")) {
            addPlayers();
            play();
        }
        else {
            rules();
            addPlayers();
            play();
        }
    }

    /**
     * Prints out the specifics of some rules for the game
     */
    public void rules() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
        System.out.println("For the very basics of the game of Uno, please refer to their website online.");
        System.out.println("However, because there are many variations to play, here are some specific rules in our version:");
        System.out.println("1. If the previous player plays a +2, you can only draw cards or play another +2 card.");
        System.out.println("2. If the previous player plays a +4, you can only draw cards or play another +4 card.");
        System.out.println("3. If the previous player plays a skip, you can only be skipped or play another skip card.");
        System.out.println("Remember to immediately call 'uno' after playing a card when you only have one card left!");
        System.out.println("Press enter to play.");
        in.nextLine();
    }

    /**
     * Adds players to the game, makes sure that there is at least 3 when the user enters the number of players
     * Then prompts the user to enter each player's name and intializes Player objects, adding them to the player list 
     */
    private void addPlayers() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
        System.out.println("Enter the number of players: ");
        int numPlayers = in.nextInt();
        while (numPlayers < 3) {
            System.out.println("You must have a minimum of 3 players. Try again.");
            numPlayers = in.nextInt();
        }
        in.nextLine();

        //creating the Player objects
        for (int i = 0; i < numPlayers; i++)
        {
            System.out.println("Enter Player " + (i + 1) + "'s name");
            String name = in.nextLine(); 
            Player player = new Player(i + 1, name, deck, pile); 
            players.add(player); 
        }
        System.out.println("Press enter to continue.");
        in.nextLine();
    }

    /**
     * General method for playing, continues for as many rounds as the user likes
     */
    public void play() {
        int round = 1;
        //keeps looping until user wants to stop playing
        while (true) {
            System.out.print("\033[H\033[2J");
            System.out.flush();
            System.out.println("Round " + round);
            //displays this heading for one second
            try {
                TimeUnit.SECONDS.sleep(1);
            }
            catch (InterruptedException e) {

            }
            System.out.print("\033[H\033[2J");
            System.out.flush();
            playGame();

            System.out.println();
            System.out.println("Play again? (y/n)");
            String play = in.nextLine();
            //error handling
            while (!play.toLowerCase().equals("y") && !play.toLowerCase().equals("n")) {
                System.out.println("Invalid input, please try again.");
                play = in.nextLine();
            }

            if (play.toLowerCase().equals("n")) {
                System.out.println("Ok, bye :)");
                break;
            }
            //making sure to reset all conditions when starting another round
            reset();
            round++;
        }
    }

    /**
     * Manages the loop of gameplay of Uno
     * Continuously executes until the game is over
     * Each turn prompts the player to either draw a card of play one, it additionally handles gameplay mechanics
     * This includes checking the validity of moves, drawing cards, skipping turns, and changing the game state accordingly.
     * Shows feedback to the players throughout the game, such as displaying the current top card and informing players
     * of actions taken. 
     */
    private void playGame() {
        while (!gameOver()) {
            Player p = players.get(0);
            if (deck.isEmpty()) {
                deck.reset();
            }
            display(p);

            System.out.println();

            System.out.println("If the previous player has played a skip card, type 's' to skip your turn.");
            System.out.println("If add cards have been played in the previous turn, type 'd' to draw all of them.");
            System.out.println("Otherwise, type 'd' to draw just one card.");
            System.out.println();
            //prompting for card
            System.out.println(p.getName() + ", please enter a card:");
            String s = in.nextLine();
            Card c = buildCard(s);

            //error handling to make sure the user input contains a valid card/selection that is allowed to be played
            boolean valid = isValidMove(c);
            //can skip when previous card is a skip
            if (s.toLowerCase().equals("s") && pile.getSkip()) valid = true;
            //can draw anytime unless the previous card is a skip
            if (s.toLowerCase().equals("d") && !pile.getSkip()) valid = true;
            while (!valid) {
                System.out.println();
                System.out.println("Invalid format/selection, please try again.");
                //repeat process
                System.out.println("Please enter a card:");
                s = in.nextLine();
                c = buildCard(s);
                valid = isValidMove(c);
                if (s.toLowerCase().equals("s") && pile.getSkip()) valid = true;
                if (s.toLowerCase().equals("d") && !pile.getSkip()) valid = true;
            }

            //Continue after the user enters a valid card
            int a = pile.getAdd();
            if (s.toLowerCase().equals("d")) {
                //drawing however many cards is in the add count of the pile and drawing one card if it is 0
                if (pile.getAdd() == 0) p.drawCard();
                else {
                    for (int i = 0; i < pile.getAdd(); i++) {
                        p.drawCard();
                    }
                    pile.setAdd();
                }
            }
            else if (s.toLowerCase().equals("s")) {
                //set skip to false so the previous user's skip card has no effect on the next user's choice
                //in other words making sure next user is not skipped if current user is skipped
                pile.setSkip(false);
            }
            else {
                //handling "uno" calling case
                if (p.size() == 2) {
                    //creating a separate scanner just to process this section of input
                    Scanner scanner = new Scanner(System.in);
                    unoCalled = false;
                    unoCorrect = false;

                    Thread t = new Thread(() -> {
                        if (scanner.hasNextLine()) {
                            String input = scanner.nextLine();
                            unoCalled = true;
                            if ("uno".equalsIgnoreCase(input)) {
                                unoCorrect = true;
                            }
                        }
                    });

                    t.start();

                    //waiting 3 seconds for input in thread
                    try {
                        t.join(3000);
                    } 
                    catch (InterruptedException e) {

                    }

                    if (unoCalled) {
                        if (unoCorrect) {
                            System.out.println("You called 'uno' in time!");
                        } 
                        //drawing card penalty
                        else {
                            System.out.println("You didn't call 'uno'.");
                            System.out.println("You were forced to draw a card.");
                            p.drawCard();
                        }
                        System.out.println("Press enter to continue.");
                        in.nextLine();
                    } 
                    //drawing card penalty
                    else {
                        System.out.println("Time's up! You didn't call 'uno' in time.");
                        System.out.println("You were forced to draw a card.");
                        p.drawCard();
                        System.out.println("Press enter twice to continue.");
                        in.nextLine();
                    }
                }  


                char colorChar;
                //for wild and wild +4 cards, user can choose what color to change the top of the pile to
                if (c.getColor() == 'W') {
                    System.out.println("Choose a color:");
                    String color = in.nextLine().toLowerCase();
                    //error handling
                    while (!color.equals("red") && !color.equals("blue") && !color.equals("green") && !color.equals("yellow")) {
                        System.out.println("Invalid format/selection, please try again.");
                        System.out.println("Choose a color:");
                        color = in.nextLine().toLowerCase();
                    }
                    if (color.equals("red")) colorChar = 'R';
                    else if (color.equals("blue")) colorChar = 'B';
                    else if (color.equals("green")) colorChar = 'G';
                    else colorChar = 'Y';
                }
                //for normal cards
                else {
                    colorChar = c.getColor();
                }

                //if user plays a skip card, set the skip field of the pile to true so that by default the next user is skipped
                //unless the next user also plays a skip card
                if (c.getSkip()) {
                    pile.setSkip(true);
                }

                p.playCard(c);
                pile.getTop().setColor(colorChar);

                //if the card played is a reverse card, reverse the order of all players in respect to the current player
                if (c.getReverse()) {
                    ArrayList<Player> temp = new ArrayList<Player>();
                    for (int i = 1; i < players.size(); i++) {
                        temp.add(players.get(i));
                    }
                    int x = 0;
                    for (int i = players.size() - 1; i > 0; i--) {
                        players.set(i, temp.get(x));
                        x++;
                    }
                }
            }
            display(p);

            if (gameOver()) {
                System.out.println();
                System.out.println("Congratulations " + p.getName() + ", you won!");
                break;
            }

            //move current player to end of the player list after they finish their turn
            players.add(players.get(0));
            players.remove(0);
            System.out.println();
            if (s.toLowerCase().equals("s")) {
                System.out.println("You were skipped.");
            }
            else if (s.toLowerCase().equals("d")) {
                if (a == 0) {
                    System.out.println("You drew a card.");
                }
                else {
                    System.out.println("You drew " + a + " cards.");
                }
            }
            else {
                System.out.println("You played a " + c.toString() + "!");
            }
            System.out.println("Press enter to end your turn.");
            in.nextLine();
        }
    }

    /**
     * Builds a card based on input, using Deck's findCard
     * Called when the user is trying to enter a card through input
     * @param s String describing the Card
     * @return created Card based on information
     */
    private Card buildCard(String s) {
        //creating a new temp deck of the full 108 cards
        Deck temp = new Deck();
        Card c = temp.findCard(s);
        //card does not exist
        if (c == null) {
            return null;
        }
        //build card if it exists
        else {
            return new Card(c.getColor(), c.getSpecial(), c.getNumber(), c.getAdd(), c.getReverse(), c.getSkip());
        }
    }

    /**
     * Analyzes if the card entered by the user is ok to play
     * 
     * The method will be fed a different new card object, and it will scan the info inside
     * this different argument object to determine if it can be played (Ex. if an identical
     * card is in the user's hand (using equals()) or if it can be played based on what the 
     * previous card was).
     * 
     * @return if the card is a valid move or not
     */
    private boolean isValidMove(Card c) {
        if (c == null) return false;
        Card top = pile.getTop(); 
        if (top == null) return true; 

        //top card is a +2
        if (top.getAdd() == 2) {
            //previous user played a +2
            if (pile.getAdd() != 0) {
                if (c.getAdd() == 2) return true;
                else return false;
            }
            //someone else already drew the 2 cards
            else {
                if (c.getColor() == top.getColor()) return true;
                else if (c.getAdd() == 2) return true;
                else if (c.getColor() == 'W') return true;
                else return false;
            }
        }
        //top card is a wild +4
        else if (top.getAdd() == 4) {
            //previous user played a wild +4
            if (pile.getAdd() != 0) {
                if (c.getAdd() == 4) return true;
                else return false;
            }
            //someone else already drew the 4 cards
            else {
                if (c.getColor() == top.getColor()) return true;
                else if (c.getColor() == 'W') return true;
                else return false;
            }
        }
        //top card is a reverse
        else if (top.getReverse()) {
            if (c.getColor() == top.getColor()) return true;
            else if (c.getReverse()) return true;
            else if (c.getColor() == 'W') return true;
            else return false;
        }
        //top card is a skip
        else if (top.getSkip()) {
            //current user should be skipped
            if (pile.getSkip()) {
                if (c.getSkip()) return true;
                else return false;
            }
            //previous user was already skipped by the top card
            else {
                if (c.getColor() == top.getColor()) return true;
                else if (c.getSkip()) return true;
                else if (c.getColor() == 'W') return true;
                else return false;
            }
        }
        //top card is a wild
        else if (top.getNumber() == -1) {
            if (c.getColor() == top.getColor()) return true;
            else if (c.getColor() == 'W') return true;
            else return false;
        }
        //top card is a normal card
        else {
            if (c.getColor() == top.getColor()) return true;
            else if (c.getNumber() == top.getNumber()) return true;
            else if (c.getColor() == 'W') return true;
            else return false;
        }
    }

    /**
     * Creates a display for the current user with essential information
     * @param p user whose turn it is
     */
    private void display(Player p) {
        System.out.print("\033[H\033[2J");
        System.out.flush();
        if (pile.getTop() == null) {
            System.out.println("Top card on pile: None");
        }
        else {
            System.out.println("Top card on pile: " + pile.getTop().toString());
        }
        System.out.print("Current color: ");
        if (pile.getTop() == null) System.out.println("None");
        else if (pile.getTop().getColor() == 'R') System.out.println("RED");
        else if (pile.getTop().getColor() == 'B') System.out.println("BLUE");
        else if (pile.getTop().getColor() == 'G') System.out.println("GREEN");
        else System.out.println("YELLOW");
        System.out.println("Add count on pile: " + pile.getAdd());
        System.out.println();
        System.out.println();
        System.out.println(p.getName() + "'s turn!");
        System.out.println("Your hand: " + p.toString());
        String n = players.get(1).getName();
        System.out.println("Next player: " + n + ", " + n + "'s hand count: " + players.get(1).size());
    }

    /**
     * Determines if this round is over by checking each player's hand
     * @return true if game is over, false if not
     */
    private boolean gameOver() {
        for (Player p : players) {
            if (p.isHandEmpty()) return true;
        }
        return false;
    }

    /**
     * Resets the game by reseting the deck, pile, and each player's hand
     */
    private void reset() {
        deck.reset();
        pile.reset();
        for (Player player : players) {
            player.resetHand();
        }
    }

    public static void main (String [] args) {
        UnoGame game = new UnoGame();
    }
}
