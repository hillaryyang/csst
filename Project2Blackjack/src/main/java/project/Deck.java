package project;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Deck {
    public ArrayList<Card> cards;
    public Random random;

    public Deck() {
        cards = new ArrayList<>();
        random = new Random();
        reset();
    }

    public Card dealCard() {
        int index = random.nextInt(cards.size());
        Card c = cards.get(index);
        cards.remove(index);
        return c;
    }

    // add cards to ArrayList
    public void reset() {
        cards.clear();
        for (int i = 0; i < 4; i++) {
            for (int j = 2; j <= 10; j++) {
                Card a = new Card(String.valueOf(j));
                cards.add(a);
            }

            cards.addAll(List.of(new Card("J"), new Card("Q"), new Card("K"), new Card("A")));
        }
    }
}