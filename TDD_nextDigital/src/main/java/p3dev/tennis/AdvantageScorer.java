package p3dev.tennis;

/**
 * Calcula la puntuación cuando un jugador tiene ventaja
 */
public class AdvantageScorer implements IScorer {

    @Override
    public boolean applies(int playerOneScore, int playerTwoScore) {
        // Ventaja: ambos tienen al menos 3 puntos y la diferencia es exactamente 1
        return playerOneScore >= 3 && playerTwoScore >= 3
                && Math.abs(playerOneScore - playerTwoScore) == 1;
    }

    @Override
    public String getScore(int playerOneScore, int playerTwoScore) {
        if (!applies(playerOneScore, playerTwoScore)) {
            throw new IllegalArgumentException("AdvantageScorer does not apply to this score");
        }

        if (playerOneScore > playerTwoScore) {
            return "Advantage Player 1";
        } else {
            return "Advantage Player 2";
        }

    }
}