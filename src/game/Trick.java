package game;

import cards.Card;
import cards.Suit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Trick {
    private static final int trickSize = 4;

    private final List<Play> plays;
    private Suit leadSuit;

    public Trick() {
        this.plays = new ArrayList<>();
        this.leadSuit = null;
    }

    public void play(Player player, Card card) {
        if (player == null) {
            throw new IllegalArgumentException("there needs to be a player");
        }

        if (card == null) {
            throw new IllegalArgumentException("there needs to be a card");
        }

        if (isComplete()) {
            throw new IllegalStateException(
                    "trick is already complete");
        }

        if (!player.hasCard(card)) {
            throw new IllegalArgumentException(player.getName() + "Does not have the following card: " + card);
        }

        if (plays.isEmpty()) {
            leadSuit = card.getSuit();
        } else {
            if (card.getSuit() != leadSuit && player.hasSuit(leadSuit)) {
                throw new IllegalArgumentException(player.getName() + "must follow suit");
            }
        }

        player.play(card);
        plays.add(new Play(player, card));
    }

    public boolean isComplete() {
        return plays.size() == trickSize;
    }

    public Suit getLeadSuit() {
        return leadSuit;
    }

    public List<Play> getPlaysSnapshot() {
        return Collections.unmodifiableList(new ArrayList<>(plays));
    }

    public boolean hasSpadeBeenPlayed() {
        for (Play p : plays) {
            if (p.card().getSuit() == Suit.SPADES) {
                return true;
            }
        }
        return false;
    }

    public Player getWinner() {
        if (!isComplete()) {
            throw new IllegalArgumentException("Trick is not completed yet to determine the winner");
        }

        Play best = plays.get(0);

        for (int i = 1; i < plays.size(); i++) {
            Play challenger = plays.get(i);
            if (beats(challenger.card(), best.card(), leadSuit)) {
                best = challenger;
            }
        }

        return best.player();
    }

    private boolean beats(Card a, Card b, Suit leadSuit) {
        boolean aIsSpade = a.getSuit() == Suit.SPADES;
        boolean bIsSpade = b.getSuit() == Suit.SPADES;

        if (aIsSpade && !bIsSpade) {
            return true;
        }

        if (!aIsSpade && bIsSpade) {
            return false;
        }

        if (aIsSpade && bIsSpade) {
            return a.getRank().getStrength() > b.getRank().getStrength();
        }

        boolean aIsLead = a.getSuit() == leadSuit;
        boolean bIsLead = b.getSuit() == leadSuit;

        if (aIsLead && !bIsLead) {
            return true;
        }
        if (!aIsLead && bIsLead) {
            return false;
        }

        return a.getRank().getStrength() > b.getRank().getStrength();
    }

    public record Play(Player player, Card card) {}
}
