package p3dev.tennis;

/**
 * Calcula la puntuación cuando ambos jugadores tienen 40 puntos (deuce)
 */
public class DeuceScorer implements IScorer {
    @Override
    public boolean applies(int playerOneScore, int playerTwoScore) {
        // Deuce: ambos tienen al menos 3 puntos y están empatados
        return playerOneScore >= 3 && playerTwoScore >= 3 && playerOneScore == playerTwoScore;
    }

    @Override
    public String getScore(int playerOneScore, int playerTwoScore) {
        if (!applies(playerOneScore, playerTwoScore)) {
            throw new IllegalArgumentException("DeuceScorer does not apply to this score");
        }
        return "Deuce";
    }
}
