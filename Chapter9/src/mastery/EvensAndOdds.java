/*
 * Program: EvensAndOdds.java
 * Purpose: Generate 25 integers from 0 to 99 and group them by parity.
 * Course: CS20 - Chapter 9, CSE 2120 Data Structures 1
 * Date: December 17, 2026
 * Source: A Guide to Programming in Java, 3rd edition, Chapter 9.
 */
package mastery;

import java.util.Random;

public class EvensAndOdds
{
    private static final int NUMBER_COUNT = 25;
    private static final int NUMBER_LIMIT = 100;

    /** pre: random is not null. post: 25 values in the inclusive range 0-99 returned. */
    public static int[] generateNumbers(Random random)
    {
        int[] numbers = new int[NUMBER_COUNT];
        for (int index = 0; index < numbers.length; index++)
        {
            numbers[index] = random.nextInt(NUMBER_LIMIT);
        }
        return numbers;
    }

    /** pre: numbers contains non-negative integers. post: matching values returned as text. */
    public static String parityLine(int[] numbers, boolean even)
    {
        String line = even ? "EVEN:" : "ODD:";
        for (int number : numbers)
        {
            if ((number % 2 == 0) == even)
            {
                line += " " + number;
            }
        }
        return line;
    }

    /** pre: none. post: each generated value displayed on its even or odd line. */
    public static void main(String[] args)
    {
        int[] numbers = generateNumbers(new Random());
        System.out.println(parityLine(numbers, true));
        System.out.println(parityLine(numbers, false));
    }
}
