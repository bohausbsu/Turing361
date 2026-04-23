package tm;

import java.util.*;
import java.io.*;

public class TMSimulator {
    public static void main(String[] args) throws FileNotFoundException {
        // makes sure we get a test file
        if (args.length != 1) {
            System.out.println("Please provide a specifications file.");
        }

        //read all lines from file
        Scanner scanner = new Scanner(new File(args[0]));

        //delimiter makes commas a seperator
        scanner.useDelimiter(",|\\s+");
        int numStates = Integer.parseInt(scanner.nextLine().trim());
        int numSigma = Integer.parseInt(scanner.nextLine().trim());
        // Gamma = {0} U Sigma
        int numSymbols = numSigma + 1;

        //read and store transitions for easy access
        Transition[][] table = new Transition[numStates][numSymbols];
        for (int i = 0; i < numStates-1; i++) {
            for (int j = 0; j < numSymbols; j++) {
                int nextState = Integer.parseInt(scanner.next());
                int symbol = Integer.parseInt(scanner.next());
                char move = scanner.next().charAt(0);

                table[i][j] = new Transition(nextState, symbol, move);
            }
        }

//        //test to check table
//        for (int i = 0; i < table.length - 1; i++) {
//            for (int j = 0; j < table[i].length; j++) {
//                Transition t = table[i][j];
//
//                System.out.println("State " + i + ", Symbol " + j + " -> Next: " + t.next + ", Write: " + t.write + ", Move: " + t.move);
//            }
//        }
//
//        String inputString = scanner.nextLine();
//        System.out.println("The input string is: " + inputString);
        Map<Integer, Integer> tape = new HashMap<>();

        if (scanner.hasNextLine()) {
            //gets the input string from the last line, if blank it is all 0's
            String input = scanner.nextLine().trim();
            //put all values onto the tape, input is a string so we need to parse to ints
            for (int i = 0; i < input.length(); i++) {
                //gets the numeric value of the character instead of ascii
                int temp = Character.getNumericValue(input.charAt(i));
                tape.put(i, temp);
            }
        }




    }
}