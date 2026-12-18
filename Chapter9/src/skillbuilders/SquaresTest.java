/*
 * Program: SquaresTest.java
 * Purpose: Check Chapter 9 calculations, array boundaries and console output.
 * Course: CS20 - CSE 2120 Data Structures 1
 * Date: December 17, 2026
 */
package skillbuilders;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class SquaresTest
{

    @Test
    public void storesExactlyFiveIndexSquares()
    {
        assertArrayEquals(new int[] {0, 1, 4, 9, 16}, Squares.createSquares());
    }

    @Test
    public void returnsIndependentArrays()
    {
        int[] changed = Squares.createSquares();
        changed[4] = -1;
        assertEquals(16, Squares.createSquares()[4]);
    }

    @Test
    public void displaysEveryValue()
    {
        PrintStream original = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try
        {
            System.setOut(new PrintStream(output));
            Squares.main(new String[0]);
            assertEquals("0\n1\n4\n9\n16\n", output.toString().replace("\r\n", "\n"));
        }
        finally { System.setOut(original); }
    }

}
