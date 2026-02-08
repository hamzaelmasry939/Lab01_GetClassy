import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class SafeInputObjTest {

    SafeInputObj input;

    @BeforeEach
    void setUp() {
    }

    @Test
    void getNonZeroLenString() {
        Scanner fake = new Scanner("Hamza\n");
        input = new SafeInputObj(fake);
        String result = input.getNonZeroLenString("Enter name");
        assertEquals("Hamza", result);
    }

    @Test
    void getRangedInt() {
        Scanner fake = new Scanner("15\n");
        input = new SafeInputObj(fake);
        int result = input.getRangedInt("Enter age", 10, 20);
        assertEquals(15, result);
    }

    @Test
    void getInt() {
        Scanner fake = new Scanner("42\n");
        input = new SafeInputObj(fake);
        int result = input.getInt("Enter number");
        assertEquals(42, result);
    }

    @Test
    void getRangedDouble() {
        Scanner fake = new Scanner("12.5\n");
        input = new SafeInputObj(fake);
        double result = input.getRangedDouble("Enter value", 10, 20);
        assertEquals(12.5, result);
    }

    @Test
    void getDouble() {
        Scanner fake = new Scanner("99.99\n");
        input = new SafeInputObj(fake);
        double result = input.getDouble("Enter cost");
        assertEquals(99.99, result);
    }

    @Test
    void getYNConfirm() {
        Scanner fake = new Scanner("Y\n");
        input = new SafeInputObj(fake);
        boolean result = input.getYNConfirm("Continue");
        assertTrue(result);
    }

    @Test
    void getRegExString() {
        Scanner fake = new Scanner("ABC123\n");
        input = new SafeInputObj(fake);
        String result = input.getRegExString("Enter code", "[A-Z]{3}[0-9]{3}");
        assertEquals("ABC123", result);
    }
}