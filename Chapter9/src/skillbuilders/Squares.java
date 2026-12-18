/*
 * Program: Squares.java
 * Purpose: Store the square of each index in a five-element array.
 * Course: CS20 - Chapter 9, CSE 2120 Data Structures 1
 * Date: December 17, 2026
 * Source: A Guide to Programming in Java, 3rd edition, Chapter 9.
 */
package skillbuilders;

public class Squares
{
    private static final int ARRAY_SIZE = 5;

    /** pre: none. post: five index squares are returned. */
    public static int[] createSquares()
    {
        int[] squares = new int[ARRAY_SIZE];
        for (int index = 0; index < squares.length; index++)
        {
            squares[index] = index * index;
        }
        return squares;
    }

    /** pre: none. post: the five stored values have been displayed. */
    public static void main(String[] args)
    {
        int[] squares = createSquares();
        for (int square : squares)
        {
            System.out.println(square);
        }
    }
}
