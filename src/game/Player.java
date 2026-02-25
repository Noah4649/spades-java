package game;

import cards.Card;
import cards.Suit;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Player {
    private final String name;
    private final List<Card> hand;

    private int bid;
    private int tricksWon;

    public Player(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("the player needs a name.");
        }
        this.name = name;
        this.hand = new ArrayList<>();
        this.bid = -1;
        this.tricksWon = 0;
    }

    public String getName() {
        return name;
    }

    public void receive(Card card) {
        if (card == null) {
            throw new IllegalArgumentException("cannot be null");
        }
        hand.add(card);
    }

    public int handSize() {
        return hand.size();
    }

    public List<Card> getHandSnapshot() {
        return Collections.unmodifiableList(new ArrayList<>(hand));
    }

    public boolean hasSuit(Suit suit) {
        if (suit == null) {
            throw new IllegalArgumentException("suit cannot be null");
        }

        for (Card c : hand) {
            if (c.getSuit() == suit) {
                return true;
            }
        }
        return false;
    }

    public boolean hasCard(Card card) {
        return hand.contains(card);
    }

    public Card play(Card card) {
        if (card == null) {
            throw new IllegalArgumentException("Card cannot be null");
        }
        boolean removed = hand.remove(card);
        if (!removed) {
            throw new IllegalArgumentException("player doesnt have that card");
        }
        return card;
    }

    public void clearHand() {
        hand.clear();
    }

    public void setBid(int bid) {
        if (bid < 0 || bid > 13) {
            throw new IllegalArgumentException("choose a valid bid");
        }
        this.bid = bid;
    }

    public int getBid() {
        return bid;
    }

    public void resetForNewHand() {
        clearHand();
        bid = -1;
        tricksWon = 0;
    }

    public void wonTrick() {
        tricksWon++;
    }

    public int getTricksWon() {
        return tricksWon;
    }

    @Override
    public String toString() {
        return name;
    }
}
