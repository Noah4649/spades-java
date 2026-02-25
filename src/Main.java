
/*import cards.Card;
import cards.Rank;
import cards.Suit;

public class Main {

    public static void main(String[] args) {

        Card card1 = new Card(Suit.SPADES, Rank.ACE);
        Card card2 = new Card(Suit.HEARTS, Rank.TEN);
        Card card3 = new Card(Suit.CLUBS, Rank.JACK);

        System.out.println(card1);
        System.out.println(card2);
        System.out.println(card3);

        System.out.println(card1.getRank().getStrength());
    }
}*/
///test for Card, Rank, and Suit.

/*import cards.Deck;

public class Main {

    public static void main(String[] args) {

        Deck deck = new Deck();
        System.out.println("Cards left: " + deck.cardsLeft());

        for (int i = 0; i < 5; i++) {
            System.out.println(deck.draw());
        }

        System.out.println("Cards left after drawing 5: " + deck.cardsLeft());
    }
}*/
/// test for the Deck Class

/*import cards.Card;
import cards.Rank;
import cards.Suit;
import game.Player;
import game.Trick;

public class Main {

    public static void main(String[] args) {

        Player n = new Player("North");
        Player e = new Player("East");
        Player s = new Player("South");
        Player w = new Player("West");

        // Give each player a single card for testing
        Card lead = new Card(Suit.HEARTS, Rank.TEN);
        Card follow = new Card(Suit.HEARTS, Rank.ACE);
        Card offSuit = new Card(Suit.CLUBS, Rank.KING);
        Card trump = new Card(Suit.SPADES, Rank.TWO);

        n.receive(lead);
        e.receive(follow);
        s.receive(offSuit);
        w.receive(trump);

        Trick trick = new Trick();
        trick.play(n, lead);     // lead hearts
        trick.play(e, follow);   // follows hearts
        trick.play(s, offSuit);  // allowed only if South has no hearts (in this test, South has only clubs)
        trick.play(w, trump);    // spade trumps

        System.out.println("Lead suit: " + trick.getLeadSuit());
        System.out.println("Spade played? " + trick.hasSpadeBeenPlayed());
        System.out.println("Winner: " + trick.getWinner());
    }
}*/
/// test for Trick.java

/**import game.Game;
import game.Player;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Player> players = List.of(
                new Player("North"),
                new Player("East"),
                new Player("South"),
                new Player("West")
        );

        Game game = new Game(players);
        game.startNewHand();

        for (Player p : game.getPlayersSnapshot()) {
            System.out.println(p.getName() + " tricks won: " + p.getTricksWon());
        }

        System.out.println("Spades broken? " + game.isSpadesBroken());
    }
}**/
/// test for the first version of Game.java (may not work due to changes in the class)

/***import game.Game;
import game.Player;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Player> players = List.of(
                new Player("North"),
                new Player("East"),
                new Player("South"),
                new Player("West")
        );

        Game game = new Game(players);

        game.startNewHand();

        System.out.println("=== FINAL RESULTS ===");

        for (Player p : game.getPlayersSnapshot()) {
            System.out.println(
                    p.getName()
                            + " | Bid: " + p.getBid()
                            + " | Tricks: " + p.getTricksWon()
            );
        }

        System.out.println();

        System.out.println(
                "Team A (" + game.getTeamA() + ") Score: "
                        + game.getTeamA().getTotalScore()
                        + " Bags: " + game.getTeamA().getBags()
        );

        System.out.println(
                "Team B (" + game.getTeamB() + ") Score: "
                        + game.getTeamB().getTotalScore()
                        + " Bags: " + game.getTeamB().getBags()
        );
    }
}***/
///another test for game

/***import game.Game;
import game.Player;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== SPADES TEST RUN ===");

        List<Player> players = List.of(
                new Player("North"),
                new Player("East"),
                new Player("South"),
                new Player("West")
        );

        Game game = new Game(players);

        game.startNewHand();

        System.out.println();
        System.out.println("=== FINAL RESULTS ===");

        for (Player p : game.getPlayersSnapshot()) {

            System.out.println(
                    p.getName()
                            + " | Bid: " + p.getBid()
                            + " | Tricks: " + p.getTricksWon()
            );
        }

        System.out.println();

        System.out.println(
                "Team A (" + game.getTeamA() + ") Score: "
                        + game.getTeamA().getTotalScore()
                        + " Bags: "
                        + game.getTeamA().getBags()
        );

        System.out.println(
                "Team B (" + game.getTeamB() + ") Score: "
                        + game.getTeamB().getTotalScore()
                        + " Bags: "
                        + game.getTeamB().getBags()
        );

        System.out.println();
        System.out.println("=== END OF HAND ===");
    }
}***/
///FINAL GAME TEST