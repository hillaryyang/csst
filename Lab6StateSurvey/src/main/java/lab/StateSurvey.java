package lab;

import java.io.*;
import java.util.*;

public class StateSurvey {
    private static Scanner in = new Scanner(System.in);
    // use in.nextLine();

    public static void main(String[] args) throws CancelledSurveyException {
        /*try {
            FileInputStream fs = new FileInputStream("states.bin");
            DataInputStream stateFile = new DataInputStream(fs);
        }
        catch(FileNotFoundException e) {
            System.out.println("File not found");
            throw new CancelledSurveyException();
        }
        catch(IOException e) {
            System.out.println("There's an I/O exception");
        }
        catch (Exception e) {
            System.out.println("Something bad happened");
        }*/

        try {
            System.out.println("Welcome to our survey. You may " + "enter \"quit\" at any time to cancel the survey.");
            int age = getAge();
            String[][]states = readStateFile();
            String state = getState(states);
            int ZIPCode = getZIPCode();
            System.out.printf("\nAge:\t\t%d\n", age);
            System.out.printf("Address:\t%s %s\n\n", ZIPCode, state);
            System.out.println("Your survey is complete!");
        }
        catch (CancelledSurveyException e) {
            System.out.println(e.getMessage());
        }
        finally {
            System.out.println("Thank you for your time.");
        }
    }

    public static String getResponseOrQuit() throws CancelledSurveyException {
        String input = in.nextLine();
        if (input.equals("quit")) throw new CancelledSurveyException();
        return input;
    }

    public static int getAge() throws CancelledSurveyException {
        int a = 0;
        while (a <= 0) {
            System.out.print("Please enter your age: ");
            String input = getResponseOrQuit();  
            
            try {
                a = Integer.parseInt(input);
                
                if (a <= 0) System.out.println("Please enter an integer greater than zero");
                else if (a < 18) {
                    System.out.println("You are too young to complete the survey.");
                    throw new CancelledSurveyException();
                }
                
            } catch (NumberFormatException e) {
                System.out.println("You've entered an invalid age.");
            }
        }
        return a;
    }

    public static String[][] readStateFile() throws CancelledSurveyException {
        try {
            FileInputStream fs = new FileInputStream("states.bin");
            DataInputStream stateFile = new DataInputStream(fs);

            String[][] states = new String[50][2];

            for (int i = 0; i < 50; i++) {
                states[i][0] = stateFile.readUTF();
                states[i][1] = stateFile.readUTF();
            }

            stateFile.close();
            fs.close();

            return states;
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
            throw new CancelledSurveyException();
        } catch (IOException e) {
            System.out.println("There's an I/O exception");
            throw new CancelledSurveyException();
        }
    }

    public static String getState(String[][] states) throws CancelledSurveyException {
        while (true) {
            System.out.print("Please enter the 2-letter abbreviation: ");
            String input = getResponseOrQuit();
            String state = input.toUpperCase();

            for (int i = 0; i < states.length; i++) {
                if (states[i][0].equals(state)) return states[i][1];
            }

            System.out.println("The state abbreviation was not found.");
        }
    }

    public static int getZIPCode() throws CancelledSurveyException {
        while (true) {
            System.out.print("Please enter your ZIP code: ");
            String input = getResponseOrQuit();

            try {
                int zip = Integer.parseInt(input);

                if (zip < 0 || zip < 10000 || zip > 99999) System.out.println("Invalid ZIP code.");
                else return zip;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input.");
            }
        }
    }
}