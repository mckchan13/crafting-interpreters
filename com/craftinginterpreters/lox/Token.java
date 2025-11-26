package com.craftinginterpreters.lox;

import com.craftinginterpreters.lox.TokenType;

class Token {
  final TokenType type;
  final String lexeme;
  final Object literal;
  final int line;

  // In Java Constructors are a Method of the same name of the class
  // They also have no return type
  Token(TokenType type, String lexeme, Object literal, int line) {
    this.type = type;
    this.lexeme = lexeme;
    this.literal = literal;
    this.line = line;
  }

  public String toString() {
    return type + " " + lexeme + " " + literal;
  }
}