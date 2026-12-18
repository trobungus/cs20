/*
 * Program: StudentRoster.java
 * Purpose: Store and display the names in a class roster.
 * Course: CS20 - Chapter 9, CSE 2120 Data Structures 1
 * Date: December 17, 2026
 * Source: A Guide to Programming in Java, 3rd edition, Chapter 9.
 */
package skillbuilders;

import java.util.Scanner;

public class StudentRoster
{
    /** pre: input contains count names; count >= 0. post: names returned in entry order. */
    public static String[] readNames(Scanner input, int count)
    {
        String[] names = new String[count];
        for (int index = 0; index < names.length; index++)
        {
            System.out.print("Student " + (index + 1) + " name: ");
            names[index] = input.nextLine();
        }
        return names;
    }

    /** pre: names is not null. post: each name is displayed under the roster title. */
    public static void displayRoster(String[] names)
    {
        System.out.println("Student Roster");
        for (String name : names)
        {
            System.out.println(name);
        }
    }

    /** pre: none. post: a valid class roster is read and displayed, or input ends. */
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        int count = -1;
        // Read whole lines so a leftover newline cannot become the first name.
        while (count < 0)
        {
            System.out.print("Number of students: ");
            if (!input.hasNextLine())
            {
                return;
            }
            try
            {
                count = Integer.parseInt(input.nextLine().trim());
            }
            catch (NumberFormatException exception)
            {
                count = -1;
            }
            if (count < 0)
            {
                System.out.println("Enter a whole number of zero or more.");
            }
        }
        String[] names = readNames(input, count);
        displayRoster(names);
    }
}
