package counter;

import java.util.Scanner;

public class Driver {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String userInput = scanner.nextLine();

       
        Counter wp = new WordProcessor();

        
        System.out.println("Word count: " + wp.countWords(userInput));
        System.out.println("Letter count: " + wp.countLetters(userInput));
        System.out.println("Sentence length: " + wp.getLength(userInput));

        scanner.close();
    }
}

