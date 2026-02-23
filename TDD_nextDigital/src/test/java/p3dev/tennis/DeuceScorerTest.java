package p3dev.tennis;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests para situación de deuce (40-40)
 */
public class DeuceScorerTest {

    // Proporciona casos de prueba para deuce
    static Stream<TestCase> deuceProvider() {
        return Stream.of(
                new TestCase(3, 3, "Deuce"),  // Deuce básico
                new TestCase(4, 4, "Deuce"),  // Deuce después de ventajas
                new TestCase(5, 5, "Deuce"),
                new TestCase(10, 10, "Deuce")
        );
    }

    @ParameterizedTest
    @MethodSource("deuceProvider")
    void should_return_deuce_when_both_players_have_same_score_above_three(TestCase testCase) {
        // Arrange
        DeuceScorer scorer = new DeuceScorer();

        // Act
        String result = scorer.getScore(testCase.playerOneScore, testCase.playerTwoScore);

        // Assert
        assertEquals(testCase.expectedResult, result,
                String.format("Expected '%s' for score %d-%d",
                        testCase.expectedResult, testCase.playerOneScore, testCase.playerTwoScore));
    }

    @org.junit.jupiter.api.Test
    void should_throw_when_deuce_scorer_does_not_apply() {
        // Arrange
        DeuceScorer scorer = new DeuceScorer();

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> scorer.getScore(3, 2));
    }

    // Clase interna para representar casos de prueba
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