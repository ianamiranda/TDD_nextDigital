package p3dev.tennis;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

/**
 * Tests para puntuación regular (0-40 puntos)
 * Siguiendo TDD: estos tests deben escribirse primero y luego implementar el código
 */
public class RegularScorerTest {

    static Stream<TestCase> regularScoreProvider() {
        return Stream.of(
                // Inicio del juego
                new TestCase(0, 0, "Love-Love"),

                // Puntuaciones del jugador 1
                new TestCase(1, 0, "Fifteen-Love"),
                new TestCase(2, 0, "Thirty-Love"),
                new TestCase(3, 0, "Forty-Love"),

                // Puntuaciones del jugador 2
                new TestCase(0, 1, "Love-Fifteen"),
                new TestCase(0, 2, "Love-Thirty"),
                new TestCase(0, 3, "Love-Forty"),

                // Puntuaciones mixtas
                new TestCase(1, 1, "Fifteen-All"),
                new TestCase(2, 1, "Thirty-Fifteen"),
                new TestCase(1, 2, "Fifteen-Thirty"),
                new TestCase(2, 2, "Thirty-All"),
                new TestCase(3, 1, "Forty-Fifteen"),
                new TestCase(1, 3, "Fifteen-Forty"),
                new TestCase(3, 2, "Forty-Thirty"),
                new TestCase(2, 3, "Thirty-Forty")
        );
    }

    @ParameterizedTest
    @MethodSource("regularScoreProvider")
    void should_return_correct_score_name_for_regular_scores(TestCase testCase) {
        // Arrange
        RegularScorer scorer = new RegularScorer();

        // Act
        String result = scorer.getScore(testCase.playerOneScore, testCase.playerTwoScore);

        // Assert
        assertEquals(testCase.expectedResult, result,
                String.format("Expected '%s' for score %d-%d",
                        testCase.expectedResult, testCase.playerOneScore, testCase.playerTwoScore));
    }

    @org.junit.jupiter.api.Test
    void should_throw_when_regular_scorer_does_not_apply() {
        // Arrange
        RegularScorer scorer = new RegularScorer();

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> scorer.getScore(4, 4));
    }

    @org.junit.jupiter.api.Test
    void should_apply_for_scores_below_four() {
        // Arrange
        RegularScorer scorer = new RegularScorer();

        // Act & Assert
        assertTrue(scorer.applies(0, 0));
        assertTrue(scorer.applies(3, 0));
        assertTrue(scorer.applies(2, 3));
        assertTrue(scorer.applies(3, 3));
    }

    @org.junit.jupiter.api.Test
    void should_not_apply_when_any_score_is_four_or_more() {
        // Arrange
        RegularScorer scorer = new RegularScorer();

        // Act & Assert
        assertFalse(scorer.applies(4, 0));
        assertFalse(scorer.applies(0, 4));
        assertFalse(scorer.applies(4, 4));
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
