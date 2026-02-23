package p3dev.tennis;

/**
 * Interfaz para calculadores de puntuación en tenis
 */
public interface IScorer {
    /**
     * Verifica si este scorer aplica para el estado actual del juego
     */
    boolean applies(int playerOneScore, int playerTwoScore);

    /**
     * Obtiene la descripción de la puntuación actual
     */
    String getScore(int playerOneScore, int playerTwoScore);
}

