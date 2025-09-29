package Problem_2;

import static org.junit.Assert.assertEquals;
import org.junit.jupiter.api.Test;


public class EvenFibonnaciSummerTests {

    @Test
    void ceiling10(){
        EvenFibonnaciSummer test = new EvenFibonnaciSummer(10);
        int expected = 10;
        assertEquals(expected, test.returnSum());
    }

}
