// Keypad.java
// Represents the keypad of the ATM
import java.util.Scanner; // program uses Scanner to obtain user input

public class Keypad {
    private Scanner input; // reads data from the command line
    private Screen screen;                      

    // no-argument constructor initializes the Scanner
    public Keypad() {
        input = new Scanner(System.in);
        screen = new Screen();
    } // end no-argument Keypad constructor

    // return an integer value entered by user 
    public int getInput() {
        int userInput = -1; // Default value to indicate invalid input
        boolean validInput = false; // Flag to check validity of input

        while (!validInput) {
            try {
                userInput = input.nextInt(); // Attempt to read user input
                validInput = true; // Input is valid
            } catch (Exception e) {
                screen.displayMessageLine("\n[Warning] Invalid input. Please input again:");
                input.nextLine(); // Clear the invalid input
            }
        }
        
        return userInput;  
    } // end method getInput
    
    public double getInputDouble(){
        double userInput = -1; // Default value to indicate invalid input
        boolean validInput = false; // Flag to check validity of input

        while (!validInput) {
            try {
                userInput = input.nextDouble(); // Attempt to read user input
                validInput = true; // Input is valid
            } catch (Exception e) {
                screen.displayMessageLine("\n[Warning] Invalid input. Please input again:");
                input.nextLine(); // Clear the invalid input
            }
        }
        
        return userInput;
    } // end method getInputDouble
    
}// end class Keypad

/**************************************************************************
 * (C) Copyright 1992-2007 by Deitel & Associates, Inc. and               *
 * Pearson Education, Inc. All Rights Reserved.                           *
 *                                                                        *
 * DISCLAIMER: The authors and publisher of this book have used their     *
 * best efforts in preparing the book. These efforts include the          *
 * development, research, and testing of the theories and programs        *
 * to determine their effectiveness. The authors and publisher make       *
 * no warranty of any kind, expressed or implied, with regard to these    *
 * programs or to the documentation contained in these books. The authors *
 * and publisher shall not be liable in any event for incidental or       *
 * consequential damages in connection with, or arising out of, the       *
 * furnishing, performance, or use of these programs.                     *
 *************************************************************************/