//Tyler Mahr
//CPSC 1061: Lab 13
//Lab Section: 002
//18/25/2023

//import classes
import java.util.Scanner;
import java.util.ArrayList;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.io.IOException;

public class Sequences {
    /**
     * recursion method that computes fibonacci sequence
     * @param input- input number from user
     * @return- returns fibonacci number of the sequence
     */
    public static int fibonacci(int input) {
        if(input <= 1) {
            return input;
        }

        return fibonacci(input - 1) + fibonacci(input - 2);

    }

    /**
     * recursion method that computes factorial sequence
     * @param input- input number from user
     * @return- returns factorial number of the sequence
     */
    public static int factorial(int input) {
        if(input <= 2) {
            return input;
        }        

        return input * factorial(input - 1);
    }

    public static void main(String[] args) throws IOException {
        //input scanner 
        Scanner scnr = new Scanner(System.in);

        //declares the array
        ArrayList<Integer> fibArray = new ArrayList<Integer>();
        ArrayList<Integer> factArray = new ArrayList<Integer>();

        //gets the number from user
        int userInput = 0;
        System.out.println("Please input a number that you want to generate for each sequence.");
        userInput = scnr.nextInt();

        //output stream for 20FibAndFactSequences.txt
        FileOutputStream fileStream = new FileOutputStream(userInput+"FibAndFactSequences.txt");
        PrintWriter outFS = new PrintWriter(fileStream);

        //for loop for fibonacci sequence
        for (int i = 0; i < userInput; i++) {
            fibArray.add(fibonacci(i));
        }

        //for loop for factorial
        for(int i = 1; i <= userInput; i++) {
            factArray.add(factorial(i));
        }

        //prints to the output to files
        outFS.print("Fibonacci: " + fibArray + "\n");
        outFS.print("Factorial: " + factArray + "\n");

        //closes input and output streams
        outFS.close();
        scnr.close();
    }

}