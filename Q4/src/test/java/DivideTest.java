import org.example.Calculator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class DivideTest {
    Calculator calc = new Calculator();

    // Tests designed with TDD and Strong Normal equivalence partitioning
    // Classes are Positive, Negative and Zero

    @Test
    @DisplayName("Positive / Positive")
    void divide_TenByTwo_ReturnsFive() {
        assertEquals(5.0, calc.divide(10.0, 2.0), 0);
    }

    @Test
    @DisplayName("Positive / Negative")
    void divide_TenByNegativeTwo_ReturnsNegativeFive() {
        assertEquals(-5.0, calc.divide(10.0, -2.0), 0);
    }

    @Test
    @DisplayName("Positive / Zero")
    void divide_TenByZero_ThrowsException() {
        assertThrows(ArithmeticException.class, () -> {
            calc.divide(10.0, 0.0);
        });
    }

    @Test
    @DisplayName("Negative / Positive")
    void divide_NegativeTenByTwo_ReturnsNegativeFive() {
        assertEquals(-5.0, calc.divide(-10.0, 2.0), 0);
    }

    @Test
    @DisplayName("Negative / Negative")
    void divide_NegativeTenByNegativeTwo_ReturnsFive() {
        // Changed after reviewing functionality of divide function
        assertEquals(5.0, calc.divide(-10.0, -2.0), 0);
    }

    @Test
    @DisplayName("Negative / Zero")
    void divide_NegativeTenByZero_ThrowsException() {
        assertThrows(ArithmeticException.class, () -> {
            calc.divide(-10.0, 0.0);
        });
    }

    @Test
    @DisplayName("Zero / Positive")
    void divide_ZeroByTwo_ReturnsZero() {
        assertEquals(0.0, calc.divide(0.0, 2.0), 0);
    }

    @Test
    @DisplayName("Zero / Negative")
    void divide_ZeroByNegativeTwo_ReturnsNegativeFive() {
        assertEquals(0.0, calc.divide(0.0, -2.0), 0);
    }

    @Test
    @DisplayName("Zero / Zero")
    void divide_ZeroByZero_ThrowsException() {
        assertThrows(ArithmeticException.class, () -> {
            calc.divide(0.0, 0.0);
        });
    }

    @Test
    void divide_TenByThreeWithoutRounding_ReturnsThreePointThreeRepeating(){
        // Added to demonstrate no rounding leading to a repeating number and floating point error
        assertEquals(3.3333333333333335, calc.divide(10.0, 3.0), 0);
    }

    @Test
    void divide_TenByThreeWithRounding_ReturnsThreePointThreeThree(){
        // Added to demonstrate rounding
        assertEquals(3.33, calc.divide(10.0, 3.0, 2), 0);
    }
}