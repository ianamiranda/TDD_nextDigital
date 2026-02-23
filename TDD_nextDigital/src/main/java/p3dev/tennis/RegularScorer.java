package p3dev.tennis;

/**
 * Calcula la puntuación en situaciones regulares (0-30 puntos para cada jugador)
 */
public class RegularScorer implements IScorer {
    private static final String[] SCORE_NAMES = {"Love", "Fifteen", "Thirty", "Forty"};

    @Override
    public boolean applies(int playerOneScore, int playerTwoScore) {
        // Aplica cuando ningún jugador tiene 4 puntos o más,
        // o cuando no están en situación de deuce/advantage
        return playerOneScore < 4 && playerTwoScore < 4;
    }

    @Override
    public String getScore(int playerOneScore, int playerTwoScore) {
        if (!applies(playerOneScore, playerTwoScore)) {
            throw new IllegalArgumentException("RegularScorer does not apply to this score");
        }

        String playerOneScoreName = SCORE_NAMES[playerOneScore];
        String playerTwoScoreName = SCORE_NAMES[playerTwoScore];

        // Empates especiales: Love-Love al inicio, resto con -All
        if (playerOneScore == playerTwoScore) {
            if (playerOneScore == 0) {
                return "Love-Love";
            }
            return playerOneScoreName + "-All";
        }

        return playerOneScoreName + "-" + playerTwoScoreName;
    }
}
