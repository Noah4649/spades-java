package game;

import java.util.List;

public class Team {
    private final Player player1;
    private final Player player2;

    private int totalScore;
    private int bags;

    public Team(Player player1, Player player2) {
        if (player1 == null || player2 == null) {
            throw new IllegalArgumentException("you need team players");
        }
        if (player1 == player2) {
            throw new IllegalArgumentException("2 different players are needed");
        }

        this.player1 = player1;
        this.player2 = player2;
        this.totalScore = 0;
        this.bags = 0;
    }

    public List<Player> getPlayers() {
        return List.of(player1, player2);
    }
    public int getTricksWon() {
        return player1.getTricksWon() + player2.getTricksWon();
    }

    public int getTeamBid() {
        return player1.getBid() + player2.getBid();
    }
    public void addScore(int points) {
        totalScore += points;
    }
    public int getTotalScore() {
        return totalScore;
    }
    public void addBags(int additionalBags) {
        bags += additionalBags;
    }
    public int getBags() {
        return bags;
    }
    public void resetHandTricks() {
        /// this is already done in game so nvm
    }
    @Override
    public String toString() {
        return player1.getName() + "&" + player2.getName();
    }
}
