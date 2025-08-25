import org.example.CalculatorBuggy;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CalculatorBuggyTest {

    private CalculatorBuggy calc;

    @BeforeEach
    void setUp() {
        calc = new CalculatorBuggy();
    }

    @Test
    void testInitialState() {
        Assertions.assertEquals("0", calc.getDisplayValue());
        Assertions.assertEquals(" ", calc.getDisplayExpr());
    }

    @Test
    void testSimpleAddition() {
        calc.handleNumber("2");
        calc.handleOp("+");
        calc.handleNumber("3");
        calc.handleEq();
        Assertions.assertEquals("5.0", calc.getDisplayValue()); // esperado (sequencial)
    }

    @Test
    void testSequentialMultiplicationBug() {
        calc.handleNumber("2");
        calc.handleOp("+");
        calc.handleNumber("3");
        calc.handleOp("*");
        calc.handleNumber("4");
        calc.handleEq();
        Assertions.assertEquals("20.0", calc.getDisplayValue());
        // BUG: deveria ser 14 (mas testamos o comportamento bugado)
    }

    @Test
    void testDivisionByZero() {
        calc.handleNumber("5");
        calc.handleOp("/");
        calc.handleNumber("0");
        calc.handleEq();
        Assertions.assertEquals("Infinity", calc.getDisplayValue()); // BUG: não trata divisão por zero
    }

    @Test
    void testClearAll() {
        calc.handleNumber("7");
        calc.handleOp("*");
        calc.handleNumber("8");
        calc.handleClearAll();
        Assertions.assertEquals("0", calc.getDisplayValue());
        Assertions.assertEquals(" ", calc.getDisplayExpr());
    }

    @Test
    void testClearEntry() {
        calc.handleNumber("9");
        calc.handleOp("+");
        calc.handleNumber("5");
        calc.handleClearEntry();
        Assertions.assertEquals("0", calc.getDisplayValue());
        Assertions.assertEquals("9 + 0", calc.getDisplayExpr());
    }

    @Test
    void testNegOnSingleNumber() {
        calc.handleNumber("9");
        calc.handleNeg();
        Assertions.assertEquals("-9", calc.getDisplayValue());
    }

    @Test
    void testNegOnExpressionBug() {
        calc.handleNumber("5");
        calc.handleOp("+");
        calc.handleNumber("2");
        calc.handleNeg();
        Assertions.assertTrue(calc.getDisplayValue().startsWith("-5 + 2"));
        // BUG: aplica sinal na expressão inteira
    }

    @Test
    void testPercent() {
        calc.handleNumber("50");
        calc.handlePercent();
        Assertions.assertEquals("0.5", calc.getDisplayValue()); // 50/100 = 0.5
    }

    @Test
    void testMultipleDotsBug() {
        calc.handleNumber("3");
        calc.handleDot();
        calc.handleNumber("1");
        calc.handleDot(); // BUG permite dois pontos em certas situações
        Assertions.assertTrue(calc.getDisplayValue().contains("."));
    }
}
