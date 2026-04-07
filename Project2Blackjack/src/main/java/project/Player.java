package project;
import java.util.ArrayList;

public class Player {
    public static Deck deck;
    public ArrayList<Card> hand;
    public int wins = 0;

    public Player() {
        hand = new ArrayList<>();
        wins = 0;
    }

    public ArrayList<Card> getHand() { return hand; }

    public int valueOfHand() {
        int val = 0;
        int numAces = 0;
        for (Card c : hand) {
            if (c.getFace().equals("J") || c.getFace().equals("Q") || c.getFace().equals("K")) {
                val += 10;
            } 
            
            else if (c.getFace().equals("A")) {
                numAces++;
                val += 11;
            } 
            
            else val += Integer.parseInt(c.getFace());

            if (val > 21 && numAces > 0) {
                val -= 10; numAces--;
            }
        }

        return val;
    }

    public void clearHand() {
        hand.clear();
    }

    public boolean stand(int otherPlayerValue) {
        if (otherPlayerValue > this.valueOfHand()) return true;
        else if (otherPlayerValue == this.valueOfHand() && this.valueOfHand() <= 15) {
            int random = (int) (Math.random() * 2);
            if (random == 0) return true;
            else return false;
        }
        else return false;
    }

    public boolean busted() {
        return valueOfHand() > 21;
    }

    public void hit() {
        hand.add(deck.dealCard());
    }

    public int win() {
        wins++;
        return wins;
    }
}