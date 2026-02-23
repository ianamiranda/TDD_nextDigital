package p3dev.tennis;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase principal que gestiona un juego de tenis
 */
public class TennisGame {
    private int playerOneScore = 0;
    private int playerTwoScore = 0;
    private final List<IScorer> scorers;

    public TennisGame() {
        this.scorers = new ArrayList<>();
        // Orden de prioridad: primero casos especiales, luego generales
        scorers.add(new WinnerScorer());
        scorers.add(new DeuceScorer());
        scorers.add(new AdvantageScorer());
        scorers.add(new RegularScorer());
    }

    /**
     * Registra un punto para el jugador 1
     */
    public void playerOneScores() {
        playerOneScore++;
    }

    /**
     * Registra un punto para el jugador 2
     */
    public void playerTwoScores() {
        playerTwoScore++;
    }

    /**
     * Obtiene la puntuación actual del juego
     */
    public String getScore() {
        for (IScorer scorer : scorers) {
            if (scorer.applies(playerOneScore, playerTwoScore)) {
                return scorer.getScore(playerOneScore, playerTwoScore);
            }
        }
        throw new IllegalStateException("No scorer found for current state");
    }
}

