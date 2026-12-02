package Lab4_code_review;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class TextSearch {

    public void parseCommand(String command) {
        if (command == null || command.isEmpty()) {
            System.out.println("No command provided.");
            return;
        }

        String[] commandParts = command.split(" ");

        if (commandParts.length == 3 && commandParts[0].equals("search")) {
            String searchStr = commandParts[1];
            String fileName = commandParts[2];
            try {
                searchFile(searchStr, fileName);
            } catch (FileNotFoundException e) {
                System.out.println("File not found: " + fileName);
            }
        } else {
            System.out.println("Invalid command. Use: search <searchStr> <fileName>");
        }

    }

    public void searchFile(String searchStr, String fileName) throws FileNotFoundException {
        boolean found = false;
        try (Scanner scan = new Scanner(new File(fileName))) {
            while (scan.hasNextLine()) {
                String line = scan.nextLine();
                if (line.toLowerCase().contains(searchStr.toLowerCase())) {
                    System.out.println(line);
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("No matches found");
        }
    }

    public static void main(String[] args) {
        System.out.println("Search by entering: search <searchString> <fileName>");
        String userInput = new Scanner(System.in).nextLine();
        new TextSearch().parseCommand(userInput);
    }

}
