import java.util.*;

public class Joker {

    public static void main(String[] args) {
        Deck deck = new Deck();

        // Deal player hand
        Card[] playerHand = {deck.dealCard(), deck.dealCard(), deck.dealCard()};
        System.out.println("Player's Hand:");
        for (Card c : playerHand) System.out.println(c);
        int playerScore = evaluateHand(playerHand);
        System.out.println("Score: " + playerScore + "\n");

        // Deal dealer hand
        Card[] dealerHand = {deck.dealCard(), deck.dealCard(), deck.dealCard()};
        System.out.println("Dealer's Hand:");
        for (Card c : dealerHand) System.out.println(c);
        int dealerScore = evaluateHand(dealerHand);
        System.out.println("Score: " + dealerScore + "\n");

        // Decide winner
        if (playerScore > dealerScore)
            System.out.println("Player wins!");
        else if (dealerScore > playerScore)
            System.out.println("Dealer wins!");
        else
            System.out.println("It's a tie!");
    }

    public static int evaluateHand(Card[] hand) {
        int[] values = new int[3];
        int[] suits = new int[3];

        for (int i = 0; i < 3; i++) {
            values[i] = hand[i].getValue();
            suits[i] = hand[i].getSuit();
        }

        Arrays.sort(values);

        boolean isFlush = suits[0] == suits[1] && suits[1] == suits[2];
        boolean isStraight = (values[2] - values[1] == 1 && values[1] - values[0] == 1) ||
                             (values[0] == 1 && values[1] == 12 && values[2] == 13); // A, Q, K case

        boolean isThreeOfKind = values[0] == values[1] && values[1] == values[2];
        boolean isPair = (values[0] == values[1]) ||
                         (values[1] == values[2]) ||
                         (values[0] == values[2]);

        if (isFlush && isStraight) return 5; // Straight Flush
        else if (isThreeOfKind) return 4;    // Three of a Kind
        else if (isStraight) return 3;       // Straight
        else if (isFlush) return 2;          // Flush
        else if (isPair) return 1;           // Pair
        else return 0;                       // High Card
    }
}

// --------------------- Card Class ---------------------
class Card {
    private int value; // 1–13
    private int suit;  // 0–3

    public Card(int v, int s) {
        value = v;
        suit = s;
    }

    public int getValue() {
        return value;
    }

    public int getSuit() {
        return suit;
    }

    public String toString() {
        String[] valueNames = {"Ace", "2", "3", "4", "5", "6", "7",
                               "8", "9", "10", "Jack", "Queen", "King"};
        String[] suitNames = {"Clubs", "Diamonds", "Hearts", "Spades"};
        return valueNames[value - 1] + " of " + suitNames[suit];
    }
}

// --------------------- Deck Class ---------------------
class Deck {
    private ArrayList<Card> cards;
    private int index;

    public Deck() {
        cards = new ArrayList<>();
        for (int suit = 0; suit < 4; suit++) {
            for (int value = 1; value <= 13; value++) {
                cards.add(new Card(value, suit));
            }
        }
        shuffle();
    }

    public void shuffle() {
        Collections.shuffle(cards);
        index = 0;
    }

    public Card dealCard() {
        if (index >= cards.size()) shuffle();
        return cards.get(index++);
    }
}
