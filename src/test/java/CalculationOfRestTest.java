import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.ru.netology.javaqa.hwcycles.CalculationOfRest;

public class CalculationOfRestTest {

    @Test
    public void testCalcMonthFirst() {
        CalculationOfRest service = new CalculationOfRest();
        int income = 10_000;
        int expenses = 3_000;
        int threshold = 20_000;
        int actual = service.calculate(income, expenses, threshold);

        int expected = 3;
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void testCalcMonthSecond() {
        CalculationOfRest service = new CalculationOfRest();
        int income = 100_000;
        int expenses = 60_000;
        int threshold = 150_000;
        int actual = service.calculate(income, expenses, threshold);

        int expected = 2;
        Assertions.assertEquals(expected, actual);

    }

}