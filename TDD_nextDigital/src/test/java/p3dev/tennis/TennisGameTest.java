package p3dev.tennis;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.lang.reflect.Field;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests de integración para TennisGame
 * TDD: Simulación de juegos completos para verificar el flujo completo
 */
public class TennisGameTest {

    @Test
    void shouldReturnLoveLove_OnStart() {
        // Arrange
        TennisGame game = new TennisGame();

        // Act
        String score = game.getScore();

        // Assert
        assertEquals("Love-Love", score);
    }

    @Test
    void testPlayerOneScoresOnce_ShouldBeFifteenLove() {
        // Arrange
        TennisGame game = new TennisGame();

        // Act
        game.playerOneScores();
        String score = game.getScore();

        // Assert
        assertEquals("Fifteen-Love", score);
    }

    @Test
    void testPlayerTwoScoresOnce_ShouldBeLoveFifteen() {
        // Arrange
        TennisGame game = new TennisGame();

        // Act
        game.playerTwoScores();
        String score = game.getScore();

        // Assert
        assertEquals("Love-Fifteen", score);
    }

    @Test
    void testBothPlayersScoreOnce_ShouldBeFifteenAll() {
        // Arrange
        TennisGame game = new TennisGame();

        // Act
        game.playerOneScores();
        game.playerTwoScores();
        String score = game.getScore();

        // Assert
        assertEquals("Fifteen-All", score);
    }

    @Test
    void testPlayerOneScoresTwice_ShouldBeThirtyLove() {
        // Arrange
        TennisGame game = new TennisGame();

        // Act
        game.playerOneScores();
        game.playerOneScores();
        String score = game.getScore();

        // Assert
        assertEquals("Thirty-Love", score);
    }

    @Test
    void testPlayerTwoScoresTwice_ShouldBeLoveThirty() {
        // Arrange
        TennisGame game = new TennisGame();

        // Act
        game.playerTwoScores();
        game.playerTwoScores();
        String score = game.getScore();

        // Assert
        assertEquals("Love-Thirty", score);
    }

    @Test
    void testScoreIsFortyAll_ShouldBeDeuce() {
        // Arrange
        TennisGame game = new TennisGame();

        // Act - Llevar a 40-40
        game.playerOneScores(); // 15-0
        game.playerOneScores(); // 30-0
        game.playerOneScores(); // 40-0
        game.playerTwoScores(); // 40-15
        game.playerTwoScores(); // 40-30
        game.playerTwoScores(); // deuce

        // Assert
        assertEquals("Deuce", game.getScore());
    }

    @Test
    void testPlayerOneAdvantageAfterDeuce_ShouldBeAdvantagePlayerOne() {
        // Arrange
        TennisGame game = new TennisGame();

        // Act - Llevar a deuce y luego ventaja jugador 1
        game.playerOneScores(); // 15-0
        game.playerOneScores(); // 30-0
        game.playerOneScores(); // 40-0
        game.playerTwoScores(); // 40-15
        game.playerTwoScores(); // 40-30
        game.playerTwoScores(); // deuce
        game.playerOneScores(); // advantage player one

        // Assert
        assertEquals("Advantage Player 1", game.getScore());
    }

    @Test
    void testPlayerTwoAdvantageAfterDeuce_ShouldBeAdvantagePlayerTwo() {
        // Arrange
        TennisGame game = new TennisGame();

        // Act - Llevar a deuce y luego ventaja jugador 2
        game.playerOneScores(); // 15-0
        game.playerOneScores(); // 30-0
        game.playerOneScores(); // 40-0
        game.playerTwoScores(); // 40-15
        game.playerTwoScores(); // 40-30
        game.playerTwoScores(); // deuce
        game.playerTwoScores(); // advantage player two

        // Assert
        assertEquals("Advantage Player 2", game.getScore());
    }

    @Test
    void testAdvantageLost_BackToDeuce() {
        // Arrange
        TennisGame game = new TennisGame();

        // Act - Deuce -> Ventaja -> Deuce
        game.playerOneScores(); // 15-0
        game.playerOneScores(); // 30-0
        game.playerOneScores(); // 40-0
        game.playerTwoScores(); // 40-15
        game.playerTwoScores(); // 40-30
        game.playerTwoScores(); // deuce
        game.playerOneScores(); // advantage player one
        game.playerTwoScores(); // deuce

        // Assert
        assertEquals("Deuce", game.getScore());
    }

    @Test
    void testPlayerOneWinsAfterAdvantage_ShouldBeWinPlayerOne() {
        // Arrange
        TennisGame game = new TennisGame();

        // Act - Deuce -> Ventaja -> Gana
        game.playerOneScores(); // 15-0
        game.playerOneScores(); // 30-0
        game.playerOneScores(); // 40-0
        game.playerTwoScores(); // 40-15
        game.playerTwoScores(); // 40-30
        game.playerTwoScores(); // deuce
        game.playerOneScores(); // advantage player one
        game.playerOneScores(); // player one wins

        // Assert
        assertEquals("Player 1 wins", game.getScore());
    }

    @Test
    void testPlayerTwoWinsAfterAdvantage_ShouldBeWinPlayerTwo() {
        // Arrange
        TennisGame game = new TennisGame();

        // Act - Deuce -> Ventaja -> Gana
        game.playerOneScores(); // 15-0
        game.playerOneScores(); // 30-0
        game.playerOneScores(); // 40-0
        game.playerTwoScores(); // 40-15
        game.playerTwoScores(); // 40-30
        game.playerTwoScores(); // deuce
        game.playerTwoScores(); // advantage player two
        game.playerTwoScores(); // player two wins

        // Assert
        assertEquals("Player 2 wins", game.getScore());
    }

    @Test
    void testPlayerOneWinsByTwoPoints_ShouldBeWinPlayerOne() {
        // Arrange
        TennisGame game = new TennisGame();

        // Act - 4-0
        game.playerOneScores(); // 15-0
        game.playerOneScores(); // 30-0
        game.playerOneScores(); // 40-0
        game.playerOneScores(); // player one wins

        // Assert
        assertEquals("Player 1 wins", game.getScore());
    }

    @Test
    void testPlayerTwoWinsByTwoPoints_ShouldBeWinPlayerTwo() {
        // Arrange
        TennisGame game = new TennisGame();

        // Act - 0-4
        game.playerTwoScores(); // 0-15
        game.playerTwoScores(); // 0-30
        game.playerTwoScores(); // 0-40
        game.playerTwoScores(); // player two wins

        // Assert
        assertEquals("Player 2 wins", game.getScore());
    }

    /**
     * Test de juego completo con múltiples deuces
     */
    @Test
    void should_handle_complete_game_with_multiple_deuces() {
        // Arrange
        TennisGame game = new TennisGame();

        // Act & Assert - Simulación de un juego largo
        game.playerOneScores(); // 15-0
        assertEquals("Fifteen-Love", game.getScore());

        game.playerTwoScores(); // 15-15
        assertEquals("Fifteen-All", game.getScore());

        game.playerOneScores(); // 30-15
        assertEquals("Thirty-Fifteen", game.getScore());

        game.playerTwoScores(); // 30-30
        assertEquals("Thirty-All", game.getScore());

        game.playerOneScores(); // 40-30
        assertEquals("Forty-Thirty", game.getScore());

        game.playerTwoScores(); // deuce
        assertEquals("Deuce", game.getScore());

        game.playerOneScores(); // advantage player one
        assertEquals("Advantage Player 1", game.getScore());

        game.playerTwoScores(); // deuce
        assertEquals("Deuce", game.getScore());

        game.playerTwoScores(); // advantage player two
        assertEquals("Advantage Player 2", game.getScore());

        game.playerOneScores(); // deuce
        assertEquals("Deuce", game.getScore());

        game.playerOneScores(); // advantage player one
        assertEquals("Advantage Player 1", game.getScore());

        game.playerOneScores(); // player one wins
        assertEquals("Player 1 wins", game.getScore());
    }

    @Test
    void should_throw_when_no_scorer_applies() throws Exception {
        // Arrange
        TennisGame game = new TennisGame();
        Field scorersField = TennisGame.class.getDeclaredField("scorers");
        scorersField.setAccessible(true);
        ((List<?>) scorersField.get(game)).clear();

        // Act & Assert
        org.junit.jupiter.api.Assertions.assertThrows(IllegalStateException.class, game::getScore);
    }
}
