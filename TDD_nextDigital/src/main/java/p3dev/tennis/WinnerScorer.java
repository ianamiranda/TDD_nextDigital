package p3dev.tennis;

/**
 * Calcula la puntuación cuando un jugador ha ganado el juego
 */
public class WinnerScorer implements IScorer {
    @Override
    public boolean applies(int playerOneScore, int playerTwoScore) {
        // Un jugador gana si tiene al menos 4 puntos y al menos 2 puntos de ventaja
        int maxScore = Math.max(playerOneScore, playerTwoScore);
        int scoreDifference = Math.abs(playerOneScore - playerTwoScore);
        return maxScore >= 4 && scoreDifference >= 2;
    }

    @Override
    public String getScore(int playerOneScore, int playerTwoScore) {
        if (!applies(playerOneScore, playerTwoScore)) {
            throw new IllegalArgumentException("WinnerScorer does not apply to this score");
        }

        if (playerOneScore > playerTwoScore) {
            return "Player 1 wins";
        } else {
            return "Player 2 wins";
        }
    }
}
