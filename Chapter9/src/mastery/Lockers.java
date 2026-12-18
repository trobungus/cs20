/*
 * Program: Lockers.java
 * Purpose: Simulate switching every nth locker for passes 2 through 100.
 * Course: CS20 - Chapter 9, CSE 2120 Data Structures 1
 * Date: December 17, 2026
 * Source: A Guide to Programming in Java, 3rd edition, Chapter 9.
 */
package mastery;

public class Lockers
{
    private static final int LOCKER_COUNT = 100;

    /** pre: none. post: all 100 final locker states are returned; true means open. */
    public static boolean[] simulate()
    {
        boolean[] lockers = new boolean[LOCKER_COUNT];
        for (int index = 0; index < lockers.length; index++)
        {
            lockers[index] = true;
        }
        for (int step = 2; step <= lockers.length; step++)
        {
            for (int number = step; number <= lockers.length; number += step)
            {
                // Locker numbers start at 1, while array indexes start at 0.
                lockers[number - 1] = !lockers[number - 1];
            }
        }
        return lockers;
    }

    /** pre: none. post: the concluding status of every locker has been displayed. */
    public static void main(String[] args)
    {
        boolean[] lockers = simulate();
        for (int index = 0; index < lockers.length; index++)
        {
            String status = "closed";
            if (lockers[index])
            {
                status = "open";
            }
            System.out.println("Locker " + (index + 1) + ": " + status);
        }
    }
}
