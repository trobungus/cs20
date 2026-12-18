/*
 * Program: Reverse.java
 * Purpose: Store indexes 0 through 9 and display them backwards.
 * Course: CS20 - Chapter 9, CSE 2120 Data Structures 1
 * Date: December 17, 2026
 * Source: A Guide to Programming in Java, 3rd edition, Chapter 9.
 */
package skillbuilders;

public class Reverse
{
    private static final int ARRAY_SIZE = 10;

    /** pre: none. post: an array holding indexes 0 through 9 is returned. */
    public static int[] createNumbers()
    {
        int[] numbers = new int[ARRAY_SIZE];
        for (int index = 0; index < numbers.length; index++)
        {
            numbers[index] = index;
        }
        return numbers;
    }

    /** pre: none. post: Countdown and the values 9 through 0 have been displayed. */
    public static void main(String[] args)
    {
        int[] numbers = createNumbers();
        System.out.println("Countdown");
        // The last valid index is length - 1, not length.
        for (int index = numbers.length - 1; index >= 0; index--)
        {
            System.out.println(numbers[index]);
        }
    }
}
