/*
 * Program: EvensAndOddsTest.java
 * Purpose: Check Chapter 9 calculations, array boundaries and console output.
 * Course: CS20 - CSE 2120 Data Structures 1
 * Date: December 17, 2026
 */
package mastery;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Random;

public class EvensAndOddsTest
{

    @Test
    public void generatesExactly25ValuesInRange()
    {
        for (int seed = 0; seed < 100; seed++)
        {
            int[] numbers = EvensAndOdds.generateNumbers(new Random(seed));
            assertEquals(25, numbers.length);
            for (int number : numbers) { assertTrue(number >= 0 && number <= 99); }
        }
    }

    @Test
    public void preservesDuplicatesAndIncludesZero()
    {
        int[] values = {0, 99, 2, 3, 2, 98, 1};
        assertEquals("EVEN: 0 2 2 98", EvensAndOdds.parityLine(values, true));
        assertEquals("ODD: 99 3 1", EvensAndOdds.parityLine(values, false));
    }

    @Test
    public void handlesAGroupWithNoMembers()
    {
        assertEquals("EVEN:", EvensAndOdds.parityLine(new int[] {1,3,99}, true));
        assertEquals("ODD:", EvensAndOdds.parityLine(new int[] {0,2,98}, false));
    }

    @Test
    public void consoleDisplaysExactly25NumbersOnTwoLines()
    {
        PrintStream original = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try
        {
            System.setOut(new PrintStream(output));
            EvensAndOdds.main(new String[0]);
            String[] lines = output.toString().trim().split("\\R");
            assertEquals(2, lines.length);
            assertTrue(lines[0].startsWith("EVEN:"));
            assertTrue(lines[1].startsWith("ODD:"));
            int count = 0;
            for (int line = 0; line < lines.length; line++)
            {
                String[] tokens = lines[line].split(" ");
                for (int index = 1; index < tokens.length; index++)
                {
                    int number = Integer.parseInt(tokens[index]);
                    assertEquals(line, number % 2);
                    count++;
                }
            }
            assertEquals(25, count);
        }
        finally { System.setOut(original); }
    }

}
