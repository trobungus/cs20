/*
 * Program: ReverseTest.java
 * Purpose: Check Chapter 9 calculations, array boundaries and console output.
 * Course: CS20 - CSE 2120 Data Structures 1
 * Date: December 17, 2026
 */
package skillbuilders;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class ReverseTest
{

    @Test
    public void storesTheIndexesRatherThanReversedValues()
    {
        assertArrayEquals(new int[] {0,1,2,3,4,5,6,7,8,9}, Reverse.createNumbers());
    }

    @Test
    public void includesBothCountdownEndpoints()
    {
        PrintStream original = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try
        {
            System.setOut(new PrintStream(output));
            Reverse.main(new String[0]);
            assertEquals("Countdown\n9\n8\n7\n6\n5\n4\n3\n2\n1\n0\n",
                    output.toString().replace("\r\n", "\n"));
        }
        finally { System.setOut(original); }
    }

    @Test
    public void keepsSeparateCallsIndependent()
    {
        int[] changed = Reverse.createNumbers();
        changed[0] = 100;
        assertEquals(0, Reverse.createNumbers()[0]);
    }

}
