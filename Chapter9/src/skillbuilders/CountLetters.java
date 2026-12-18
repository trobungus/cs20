/*
 * Program: CountLetters.java
 * Purpose: Count A-Z letters in a phrase, ignoring spaces and punctuation.
 * Course: CS20 - Chapter 9, CSE 2120 Data Structures 1
 * Date: December 17, 2026
 * Source: A Guide to Programming in Java, 3rd edition, Chapter 9.
 */
package skillbuilders;

import java.util.Scanner;

public class CountLetters
{
    private static final char FIRST_LETTER = 'A';
    private static final char LAST_LETTER = 'Z';

    /** pre: phrase is not null. post: case-insensitive A-Z frequencies are returned. */
    public static int[] countLetters(String phrase)
    {
        int[] counts = new int[LAST_LETTER - FIRST_LETTER + 1];
        char[] letters = phrase.toCharArray();
        for (char letter : letters)
        {
            // Convert only a-z; characters outside the A-Z alphabet are ignored.
            if (letter >= 'a' && letter <= 'z')
            {
                letter = (char) (letter - 'a' + FIRST_LETTER);
            }
            if (letter >= FIRST_LETTER && letter <= LAST_LETTER)
            {
                counts[letter - FIRST_LETTER]++;
            }
        }
        return counts;
    }

    /** pre: none. post: frequencies for the entered phrase have been displayed. */
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a phrase: ");
        if (!input.hasNextLine())
        {
            return;
        }
        int[] counts = countLetters(input.nextLine());
        for (int index = 0; index < counts.length; index++)
        {
            System.out.println((char) (FIRST_LETTER + index) + ": " + counts[index]);
        }
    }
}
