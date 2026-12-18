/*
 * Program: LockersTest.java
 * Purpose: Check Chapter 9 calculations, array boundaries and console output.
 * Course: CS20 - CSE 2120 Data Structures 1
 * Date: December 17, 2026
 */
package mastery;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class LockersTest
{

    @Test
    public void onlyPerfectSquareLockersRemainOpen()
    {
        boolean[] lockers = Lockers.simulate();
        assertEquals(100, lockers.length);
        for (int number = 1; number <= 100; number++)
        {
            int root = (int) Math.sqrt(number);
            assertEquals(root * root == number, lockers[number - 1], "Locker " + number);
        }
    }

    @Test
    public void exactlyTenLockersAreOpen()
    {
        int count = 0;
        for (boolean open : Lockers.simulate()) { if (open) { count++; } }
        assertEquals(10, count);
    }

    @Test
    public void displaysAll100ConcludingStatuses()
    {
        PrintStream original = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        try
        {
            System.setOut(new PrintStream(output));
            Lockers.main(new String[0]);
            String[] lines = output.toString().trim().split("\\R");
            assertEquals(100, lines.length);
            assertEquals("Locker 1: open", lines[0]);
            assertEquals("Locker 2: closed", lines[1]);
            assertEquals("Locker 100: open", lines[99]);
        }
        finally { System.setOut(original); }
    }

}
