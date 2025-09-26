package Problem_1;

import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertEquals;

public class FactorsTests {

    @Test
    void sumOfFactorTen(){
        int result = Factors.sumOfFactorsOfThreeAndFive(10);
        int expected = 23;
        assertEquals(expected, result);
    }

    @Test
    void sumOfFactorThousand(){
        int result = Factors.sumOfFactorsOfThreeAndFive(1000);
        int expected = 233168;
        assertEquals(expected, result);
    }

}
