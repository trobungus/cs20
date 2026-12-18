/*
 * Program: CountLettersTest.java
 * Purpose: Check Chapter 9 calculations, array boundaries and console output.
 * Course: CS20 - CSE 2120 Data Structures 1
 * Date: December 17, 2026
 */
package skillbuilders;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;

public class CountLettersTest
{

    @Test
    public void ignoresSpacesPunctuationAndDigits()
    {
        int[] expected = new int[26];
        expected[0] = 2;
        expected[1] = 2;
        expected[25] = 2;
        assertArrayEquals(expected, CountLetters.countLetters("Aa B!b zZ 123?"));
    }

    @Test
    public void handlesEmptyAndNonAlphabeticPhrases()
    {
        assertArrayEquals(new int[26], CountLetters.countLetters(""));
        assertArrayEquals(new int[26], CountLetters.countLetters(" 123 !@#$ []"));
    }

    @Test
    public void countsTheFullAlphabet()
    {
        int[] counts = CountLetters.countLetters("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz");
        assertEquals(26, counts.length);
        for (int count : counts) { assertEquals(2, count); }
    }

    @Test
    public void acceptsAnEntireConsoleLine()
    {
        InputStream originalInput = System.in;
        PrintStream originalOutput = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try
        {
            System.setIn(new ByteArrayInputStream("A cat!\n".getBytes()));
            System.setOut(new PrintStream(output));
            CountLetters.main(new String[0]);
            String text = output.toString();
            assertTrue(text.contains("A: 2"));
            assertTrue(text.contains("C: 1"));
            assertTrue(text.contains("T: 1"));
            assertTrue(text.contains("Z: 0"));
        }
        finally
        {
            System.setIn(originalInput);
            System.setOut(originalOutput);
        }
    }

}
