package p3dev.tennis;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests para determinar el ganador de un juego
 * TDD: Un jugador gana cuando tiene al menos 4 puntos y al menos 2 de ventaja
 */
public class WinnerScorerTest {

    static Stream<TestCase> winnerProvider() {
        return Stream.of(
                // Jugador 1 gana sin deuce
                new TestCase(4, 0, "Player 1 wins"),
                new TestCase(4, 1, "Player 1 wins"),
                new TestCase(4, 2, "Player 1 wins"),

                // Jugador 1 gana después de deuce
                new TestCase(5, 3, "Player 1 wins"),
                new TestCase(6, 4, "Player 1 wins"),
                new TestCase(10, 8, "Player 1 wins"),

                // Jugador 2 gana sin deuce
                new TestCase(0, 4, "Player 2 wins"),
                new TestCase(1, 4, "Player 2 wins"),
                new TestCase(2, 4, "Player 2 wins"),

                // Jugador 2 gana después de deuce
                new TestCase(3, 5, "Player 2 wins"),
                new TestCase(4, 6, "Player 2 wins"),
                new TestCase(8, 10, "Player 2 wins")
        );
    }

    @ParameterizedTest
    @MethodSource("winnerProvider")
    void should_return_winner_when_player_has_at_least_four_points_and_two_point_lead(TestCase testCase) {
        // Arrange
        WinnerScorer scorer = new WinnerScorer();

        // Act
        String result = scorer.getScore(testCase.playerOneScore, testCase.playerTwoScore);

        // Assert
        assertEquals(testCase.expectedResult, result,
                String.format("Expected '%s' for score %d-%d",
                        testCase.expectedResult, testCase.playerOneScore, testCase.playerTwoScore));
    }

    @org.junit.jupiter.api.Test
    void should_throw_when_winner_scorer_does_not_apply() {
        // Arrange
        WinnerScorer scorer = new WinnerScorer();

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> scorer.getScore(4, 3));
    }

    static class TestCase {
        int playerOneScore;
        int playerTwoScore;
        String expectedResult;

        TestCase(int playerOneScore, int playerTwoScore, String expectedResult) {
            this.playerOneScore = playerOneScore;
            this.playerTwoScore = playerTwoScore;
            this.expectedResult = expectedResult;
        }

        @Override
        public String toString() {
            return String.format("%d-%d should return \"%s\"",
                    playerOneScore, playerTwoScore, expectedResult);
        }
    }
}
