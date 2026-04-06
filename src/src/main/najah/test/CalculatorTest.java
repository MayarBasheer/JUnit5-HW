package main.najah.test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.concurrent.TimeUnit;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import main.najah.code.Calculator;

@TestMethodOrder(OrderAnnotation.class)
@DisplayName("Calculator Tests")
@Execution(ExecutionMode.CONCURRENT)
public class CalculatorTest {

    private Calculator calculator;

    @BeforeAll
    static void beforeAll() {
        System.out.println("BeforeAll: Calculator tests started");
    }

    @AfterAll
    static void afterAll() {
        System.out.println("AfterAll: Calculator tests finished");
    }

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
        System.out.println("BeforeEach: setup complete");
    }

    @AfterEach
    void tearDown() {
        System.out.println("AfterEach: cleanup complete");
    }

    @Test
    @Order(1)
    @DisplayName("Add valid numbers")
    void testAdd() {
        int result = calculator.add(1, 2, 3);

        assertEquals(6, result);
        assertNotEquals(5, result);
    }

    @ParameterizedTest
    @Order(2)
    @DisplayName("Parameterized factorial test")
    @CsvSource({
        "0,1",
        "1,1",
        "3,6",
        "5,120"
    })
    void testFactorial(int input, int expected) {
        assertEquals(expected, calculator.factorial(input));
    }

    @Test
    @Order(3)
    @DisplayName("Divide valid numbers")
    void testDivide() {
        int result = calculator.divide(10, 2);

        assertEquals(5, result);
        assertTrue(result > 0);
    }

    @Test
    @Order(4)
    @DisplayName("Division by zero should throw exception")
    void testDivideByZero() {
        ArithmeticException ex = assertThrows(
                ArithmeticException.class,
                () -> calculator.divide(10, 0));

        assertEquals("Cannot divide by zero", ex.getMessage());
    }

    @Test
    @Order(5)
    @DisplayName("Negative factorial should throw exception")
    void testNegativeFactorial() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.factorial(-3));

        assertEquals("Negative input", ex.getMessage());
    }

    @Test
    @Order(6)
    @Timeout(value = 500, unit = TimeUnit.MILLISECONDS)
    @DisplayName("Factorial finishes before timeout")
    void testTimeout() {
        assertEquals(720, calculator.factorial(6));
    }

    @Test
    @Disabled("This test fails intentionally. Fix by changing expected result to 6.")
    @DisplayName("Intentional failing test")
    void failingTest() {
        assertEquals(100, calculator.add(1, 2, 3));
    }
}
