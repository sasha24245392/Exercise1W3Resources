package exerciseone;
import java.util.Scanner;
/**
 *
 * @author alexs
 */
public class ExerciseOne {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        //literally the exercise#1?
        System.out.print("Hello! \nOleksandr Matyiuk\n");
        //extra #1, print: "Hello, [Oleksandr Matyiuk]"
        System.out.println("\"Hello, [Oleksandr Matyiuk]\"");
        //to space out in between exercises
        for(int i0 = 0; i0 < 3; i0++)
            {
                System.out.println();  
            }
        //an extra greeting msg for a user
        System.out.println("Greetings!");
        //add scanner to ask user for a prompt for their name
        Scanner input1 = new Scanner(System.in);
        //create strings for last name, first name and full name
        String lastName; String firstName; String fullName;
        //ask user for necessary info
        System.out.println("Please enter your first name: ");
        firstName = input1.nextLine();
        System.out.println("Please enter your last name: ");
        lastName = input1.nextLine();
        //connect two strings for a fullname
        fullName = firstName + " " + lastName;
        //rewrite the exercise and extra#1 cuz I am lazy to erase ones with my name
        System.out.print("Hello! \n" + fullName + "\n");
        //extra#1
        System.out.println("\"Hello, [" + fullName + "]\"");
        //one line for spacing; create string hi for "hello" being printed in uppercase
        System.out.println();
        String hi = "Hello";
        //extra #2 print: "Hello" in uppercase and "Name" in lowercase
        System.out.println("\"" + hi.toUpperCase() + " [" 
                                + fullName.toLowerCase() + "]/");
        //extra #3 print: hello and my name but each letter is on a new line
        System.out.println();//spacing
        String msg = hi + " " + fullName;//just to "connect" them together
        //converting string "msg" into a chararray
        char[] ca1 = msg.toCharArray(); 
        /*loop to print every character of a string msg; : means "for each", so
        it'd take every char from an char array ca, which is literally just string 
        msg separated by characters, so it'd print every character;println would
        move the line every time
        */
        for(char ch1 : ca1)
            {
                System.out.println(ch1);
            }
        //separation lines again
        for(int i1 = 0; i1 < 3; i1++)
            {
                System.out.println();
            }
        /*i want to rewrite this loop cuz i saw the other variation; a lil bit difficult,
        but just so i know and practice
        */
        for(int i2 = 0; i2 < ca1.length; i2++)//<ca.length until ca array ends, meaning the end of the string msg
            {//i2 = 0 is just to set a value; i2++will count every char of string msg, and so it'd go in order
                System.out.println(ca1[i2]);//i2++ keeps the order, and [i2] gers every ca's char in the same order, then prints it
            }
        //extra #4 print hello and fullname but reverse the order of characters
        //separation lines
        for(int i3 = 0; i3 < 3l; i3++)
            {
                System.out.println();
            }  
        //work with the same array, but now I'll need to rewrite for loop with i--
        for(int i4 = ca1.length - 1; i4 > -1; i4--)//i wonder why i need to subtract 1 and make -1 as a lower bound instead of 0
            {
                System.out.print(ca1[i4]);//print instead of println cuz the same line
            }
        //to move green line
        System.out.println("\n");
    }
    
}
