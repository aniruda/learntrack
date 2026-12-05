package com.airtribe.learntrack.ui;

import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.util.InputValidator;

import java.util.Scanner;

/**
 * Package-private (default access): only the ui package needs to read from the console.
 */
class ConsoleInput {

    private final Scanner scanner;

    ConsoleInput(Scanner scanner) {
        this.scanner = scanner;
    }

    String readLine(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {
            throw new IllegalStateException("Input stream closed.");
        }
        return scanner.nextLine().trim();
    }

    int readInt(String prompt) throws InvalidInputException {
        return InputValidator.parseInt(readLine(prompt), "Input");
    }

    int readPositiveInt(String prompt, String fieldName) throws InvalidInputException {
        return InputValidator.parsePositiveInt(readLine(prompt), fieldName);
    }
}
