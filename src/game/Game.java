package game;

import cards.Card;
import cards.Deck;
import cards.Suit;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Game {
    private static final int PLAYER_COUNT = 4;
    private static final int CARDS_PER_PLAYER = 13;
    private final List<Player> players;
    private Deck deck;
    private int leaderIndex;
    private boolean spadesBroken;
    private Team teamA;
    private Team teamB;
    private final Scanner scanner = new Scanner(System.in);

    public Game(List<Player> players) {
        if (players == null || players.size() != PLAYER_COUNT) {
            throw new IllegalArgumentException("Spade needs 4 players to work");
        }
        this.players = new ArrayList<>(players);
        this.leaderIndex = 0;
        this.spadesBroken = false;
        this.teamA = new Team(players.get(0), players.get(2));
        this.teamB = new Team(players.get(1), players.get(3));
    }

    public void startNewHand() {
        for (Player p : players) {
            p.resetForNewHand();
        }
        deck = new Deck();
        deal();

        showHands();

        spadesBroken = false;
        biddingPhase();

        playAllTricks(); ///temp auto play to test flow
        scoreHand();
    }

    private void deal() {
        for (int i = 0; i < CARDS_PER_PLAYER; i++) {
            for (Player player : players) {
                player.receive(deck.draw());
            }
        }
    }

    private void scoreHand() {
        System.out.println("---SCORE---");

        scoreTeam(teamA);
        scoreTeam(teamB);

        System.out.println("Team A score: " + teamA.getTotalScore() + " (bags:" + teamA.getBags() + ")");
        System.out.println("Team B score: " + teamB.getTotalScore() + " (bags:" + teamB.getBags() + ")");
    }

    private void scoreTeam(Team team) {
        int teamBid = team.getTeamBid();
        int tricksWon = team.getTricksWon();

        int nilBonus = handleNil(team);


        if (tricksWon >= teamBid) {
                int overTricks = tricksWon - teamBid;
                team.addScore(teamBid * 10);
                team.addScore(overTricks);
                team.addBags(overTricks);
        } else {
                team.addScore(-teamBid * 10);
        }


        team.addScore(nilBonus);

        if (team.getBags() >= 10) {
            team.addScore(-100);
            team.addBags(-10);
        }
    }

    private int handleNil(Team team) {
        int bonus = 0;

        for (Player p :team.getPlayers()) {
            if (p.getBid() == 0) {
                if (p.getTricksWon() == 0) {
                    bonus += 100;
                    System.out.println(p.getName() + " got NIL (+100)");
                } else {
                    bonus -= 100;
                    System.out.println(p.getName() + " failed NIL (-100)");
                }
            }
        }
        return bonus;
    }

    private void playAllTricks() {
        for (int trickNum = 1; trickNum <= CARDS_PER_PLAYER; trickNum++) {
            Trick trick = new Trick();

            System.out.println();
            System.out.println("--- Trick " + trickNum + " ---");

            for (int offset = 0; offset < PLAYER_COUNT; offset++) {
                int idx = (leaderIndex + offset) % PLAYER_COUNT;
                Player current = players.get(idx);

                Card chosen = playCardFromConsole(current, trick);
                trick.play(current, chosen);
            }

            if (trick.hasSpadeBeenPlayed()) {
                spadesBroken = true;
            }

            Player winner = trick.getWinner();
            winner.wonTrick();

            leaderIndex = players.indexOf(winner);

            /// the following line is just for debuginng purposes
            System.out.println("trick" + trickNum + " winner: " + winner.getName());
        }
    }

    /**
     * temp bot logic to test game:
     * must follow suit when possible
     * cant use spades if leading and spades not broken if possible
     * play first available legal card
     */
    private Card chooseCardToPlay(Player player, Trick trick) {
        List<Card> hand = player.getHandSnapshot();

        if (hand.isEmpty()) {
            throw new IllegalStateException(player.getName() + " has no cards to play");
        }
        Suit lead = trick.getLeadSuit();
        if (lead != null) {
            for (Card c : hand) {
                if (c.getSuit() == lead) {
                    return c;
                }
            }
            /// again just for testings sake, if no suit in hand play the first available legal card
        return hand.get(0);
        }
        if (!spadesBroken) {
            for (Card c : hand) {
                if(c.getSuit() != Suit.SPADES) {
                    return c;
                }
            }
            return hand.get(0);
        }
        return hand.get(0);
    }

    public boolean isSpadesBroken() {
        return spadesBroken;
    }

    public List<Player> getPlayersSnapshot() {
        return new ArrayList<>(players);
    }

    public Team getTeamA() {
        return teamA;
    }

    public Team getTeamB() {
        return teamB;
    }
    private void biddingPhase() {
        System.out.println("--- BIDDING---");

        for (int offset = 0; offset < PLAYER_COUNT; offset++) {
            int idx = (leaderIndex + offset) % PLAYER_COUNT;
            Player current = players.get(idx);

            int bid = -1;

            while (true) {
                System.out.println(current.getName() + ", enter a bid(0-13)");

                if (scanner.hasNextInt()) {
                    bid = scanner.nextInt();

                    if (bid >= 0 && bid <= 13) {
                        break;
                    }
                } else {
                    scanner.next();
                }
                System.out.println("Invalid bid, choose a bid between 0 and 13 please.");
            }
            current.setBid(bid);
        }
        System.out.println();
        System.out.println("Team A bid is: " + teamA.getTeamBid());
        System.out.println("Team B bid is: " + teamB.getTeamBid());
        System.out.println();
    }

    private Card playCardFromConsole(Player player, Trick trick) {
        List<Card> hand = player.getHandSnapshot();

        while (true) {
            System.out.println();
            System.out.println(player.getName() + "'s turn");

            for (int i = 0; i < hand.size(); i++) {
                System.out.println(i + ": " + hand.get(i));
            }

            System.out.println("Choose a card index: ");

            if (!scanner.hasNextInt()) {
                scanner.next();
                System.out.println("Invalid input");
                continue;
            }

            int index = scanner.nextInt();
            scanner.nextLine();

            if (index < 0 || index >= hand.size()) {
                System.out.println("Invalid index");
                continue;
            }

            Card chosen = hand.get(index);

            Suit lead = trick.getLeadSuit();
            if (lead != null && chosen.getSuit() != lead && player.hasSuit(lead)) {
                System.out.println("you must follow suit: " + lead);
                continue;
            }
            return chosen;
        }
    }

    private void showHands() {
        System.out.println("---Hands---");

        for (Player p : players) {
            System.out.println();
            System.out.println(p.getName() + "'s hand:");

            List<Card> hand = p.getHandSnapshot();

            for (int i = 0; i < hand.size(); i++) {
                System.out.println(hand.get(i));
            }
        }
        System.out.println();
    }
}
