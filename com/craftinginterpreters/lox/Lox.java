package com.craftinginterpreters.lox;

import com.craftinginterpreters.lox.Token;
import com.craftinginterpreters.lox.TokenType;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class Lox {
  static boolean hadError = false;

  public static void main(String[] args) throws IOException {
    if (args.length > 1) {
      System.out.println("Usage: jlox [script]");
      System.exit(64);
    } else if (args.length == 1) {
      runFile(args[0]);
    } else {
      runPrompt();
    }
  }

  private static void runFile(String path) throws IOException {
    byte[] bytes = Files.readAllBytes(Paths.get(path));
    run(new String(bytes, Charset.defaultCharset()));

    if (hadError)
      System.exit(65);
  }

  private static void runPrompt() {
    InputStreamReader input = new InputStreamReader(System.in);
    BufferedReader reader = new BufferedReader(input);

    try {
      // equivalent to while (true) aka infinite loop
      // a for loop without a declared variable, ending condition and iteration
      // operation
      // hence the double semi colon
      for (;;) {
        System.out.print("> ");
        // reader.readLine can throw an exception
        // so the intellisense forces me to wrap it in a try catch block
        String line = reader.readLine();
        // the line is null if it reaches end of file or
        // the user input a Ctrl + D command, terminating the prompt
        if (line == null)
          break;
        run(line);
        hadError = false;
      }
    } catch (Exception e) {
      System.out.println("Exception occurred");
    }
  }

  private static void run(String source) {
    // marked out for now due to lack of a token or scanner class
    Scanner scanner = new Scanner(source);
    List<Token> tokens = scanner.scanTokens();

    for (Token token : tokens) {
      System.out.println(token);
    }

  }

  static void error(int line, String message) {
    report(line, "", message);
  }

  static void report(int line, String where, String message) {
    System.err.println("[line " + line + "] Error" + where + ": " + message);
    hadError = true;
  }

}