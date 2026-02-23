package p3dev.tennis;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

/**
 * Tests para situación de ventaja
 * TDD: Verificar que un jugador con un punto de ventaja sobre el otro (después de deuce) sea reconocido
 */
public class AdvantageScorerTest {

    static Stream<TestCase> advantageProvider() {
        return Stream.of(
                // Ventaja jugador 1
                new TestCase(4, 3, "Advantage Player 1"),
                new TestCase(5, 4, "Advantage Player 1"),
                new TestCase(6, 5, "Advantage Player 1"),
                new TestCase(10, 9, "Advantage Player 1"),

                // Ventaja jugador 2
                new TestCase(3, 4, "Advantage Player 2"),
                new TestCase(4, 5, "Advantage Player 2"),
                new TestCase(5, 6, "Advantage Player 2"),
                new TestCase(9, 10, "Advantage Player 2")
        );
    }

    @ParameterizedTest
    @MethodSource("advantageProvider")
    void should_return_advantage_when_one_player_has_one_point_lead_after_deuce(TestCase testCase) {
        // Arrange
        AdvantageScorer scorer = new AdvantageScorer();

        // Act
        String result = scorer.getScore(testCase.playerOneScore, testCase.playerTwoScore);

        // Assert
        assertEquals(testCase.expectedResult, result,
                String.format("Expected '%s' for score %d-%d",
                        testCase.expectedResult, testCase.playerOneScore, testCase.playerTwoScore));
    }

    @org.junit.jupiter.api.Test
    void should_throw_when_advantage_scorer_does_not_apply() {
        // Arrange
        AdvantageScorer scorer = new AdvantageScorer();

        // Act & Assert
        assertThrows(IllegalArgumentException.class, () -> scorer.getScore(4, 2));
    }

    @org.junit.jupiter.api.Test
    void should_apply_when_both_at_least_three_and_difference_is_one() {
        // Arrange
        AdvantageScorer scorer = new AdvantageScorer();

        // Act & Assert
        assertTrue(scorer.applies(4, 3));
        assertTrue(scorer.applies(3, 4));
        assertTrue(scorer.applies(10, 9));
    }

    @org.junit.jupiter.api.Test
    void should_not_apply_when_not_in_advantage_state() {
        // Arrange
        AdvantageScorer scorer = new AdvantageScorer();

        // Act & Assert
        assertFalse(scorer.applies(3, 3));
        assertFalse(scorer.applies(4, 2));
        assertFalse(scorer.applies(2, 3));
        assertFalse(scorer.applies(5, 5));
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
