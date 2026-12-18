package mn.edu.must.sqat;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    @DisplayName("add: эерэг тоонууд")
    void addPositive() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    @DisplayName("add: сөрөг тоо")
    void addNegative() {
        assertEquals(-1, calc.add(2, -3));
    }

    @Test
    @DisplayName("subtract: энгийн тохиолдол")
    void subtractBasic() {
        assertEquals(4, calc.subtract(7, 3));
    }

    @Test
    @DisplayName("subtract: үр дүн сөрөг")
    void subtractNegativeResult() {
        assertEquals(-4, calc.subtract(3, 7));
    }

    @Test
    @DisplayName("multiply: эерэг ба сөрөг тоо")
    void multiplyPositiveAndNegative() {
        assertEquals(-12, calc.multiply(3, -4));
    }

    @Test
    @DisplayName("divide: үлдэгдэлтэй бүхэл тоон хуваалт")
    void divideBasic() {
        assertEquals(5, calc.divide(10, 2));
        assertEquals(-3, calc.divide(10, -3));
    }

    @Test
    @DisplayName("divide: тэгээр хуваахад алдаа шиднэ")
    void divideByZero() {
        IllegalArgumentException error = assertThrows(
                IllegalArgumentException.class,
                () -> calc.divide(10, 0));
        assertEquals("0-д хуваах боломжгүй", error.getMessage());
    }

    @Test
    @DisplayName("percentOf: эерэг хувийг бодно")
    void percentOfPositiveValue() {
        assertEquals(12.5, calc.percentOf(25, 200));
    }

    @Test
    @DisplayName("percentOf: сөрөг хувийг бодно")
    void percentOfNegativeValue() {
        assertEquals(-25.0, calc.percentOf(-1, 4));
    }

    @Test
    @DisplayName("percentOf: хуваарь тэг бол тэг буцаана")
    void percentOfZeroDenominator() {
        assertEquals(0.0, calc.percentOf(50, 0));
    }
}
