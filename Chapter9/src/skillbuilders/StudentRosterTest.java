/*
 * Program: StudentRosterTest.java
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
import java.util.Scanner;

public class StudentRosterTest
{

    @Test
    public void preservesSpacesAndEntryOrder()
    {
        String[] names = StudentRoster.readNames(new Scanner("Alex Lee\nSam\nJo Park\n"), 3);
        assertArrayEquals(new String[] {"Alex Lee", "Sam", "Jo Park"}, names);
    }

    @Test
    public void acceptsAnEmptyClass()
    {
        assertEquals(0, StudentRoster.readNames(new Scanner(""), 0).length);
    }

    @Test
    public void validatesTheCountAndDisplaysTheRoster()
    {
        InputStream originalInput = System.in;
        PrintStream originalOutput = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try
        {
            System.setIn(new ByteArrayInputStream("bad\n-1\n2\nAlex Lee\nSam\n".getBytes()));
            System.setOut(new PrintStream(output));
            StudentRoster.main(new String[0]);
            String text = output.toString().replace("\r\n", "\n");
            assertTrue(text.contains("Enter a whole number of zero or more."));
            assertTrue(text.endsWith("Student Roster\nAlex Lee\nSam\n"));
        }
        finally
        {
            System.setIn(originalInput);
            System.setOut(originalOutput);
        }
    }

}
