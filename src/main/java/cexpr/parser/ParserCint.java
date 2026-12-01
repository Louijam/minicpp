package cexpr.parser;

import cexpr.ast.*;
import cexpr.lexer.Token;
import java.util.List;

public class ParserCint {

  private int current;
  private List<Token> tokens;


  private boolean isAtEnd() {
    return peek().kind() == Token.TokenKind.EOF;
  }

  private Token peek() {
    return peek(0);
  }

  private Token peek(int la) {
    if (la < 0 || current + la >= tokens.size()) {
      return tokens.getLast();
    }
    return tokens.get(current + la);
  }

  private Token advance() {
    return isAtEnd() ? tokens.getLast() : tokens.get(current++);
  }

  private boolean check(Token.TokenKind expected) {
    return expected == peek().kind();
  }

  private Token match(Token.TokenKind expected) {
    if (check(expected)) return advance();
    throw new RuntimeException("Unexpected token: " + peek());
  }

  public Expr parse(List<Token> tokens) {
    this.tokens = tokens; current=0;
    Expr expr = parseExpr();

    if (isAtEnd()) {
      return expr;
    }

    throw new RuntimeException("Unexpected token: " + peek());
  }

  private Expr parseExpr() {
    Expr left = parseTerm();

    while (check(Token.TokenKind.PLUS) || check(Token.TokenKind.MINUS)) {

      Token operator = advance();
      Expr right = parseTerm();

      if (operator.kind() == Token.TokenKind.PLUS) {
        left = new AddExpr(left, right);
      } else {
        left = new SubExpr(left, right);
      }
    }

    return left;
  }

  private Expr parseTerm(){
    Expr left=parseAtom();
    while (check(Token.TokenKind.MUL) || check(Token.TokenKind.DIV)) {
      Token operator = advance();
      Expr right = parseAtom();

      if (operator.kind() == Token.TokenKind.MUL) {
        left = new MulExpr(left, right);
      } else {
        left = new DivExpr(left, right);
      }

    }
    return left;
  }

  private Expr parseAtom() {
    if(check(Token.TokenKind.MINUS)){
      advance();
      Expr unaer=parseAtom();

      return new NegExpr(unaer);

    }
    else if (check(Token.TokenKind.INT)) {
      Token token = advance();

      int number = Integer.parseInt(token.lexeme());

      return new IntLiteral(number);

    } else if (check(Token.TokenKind.LPAREN)) {
      advance();

      Expr factor = parseExpr();

      match(Token.TokenKind.RPAREN);

      return factor;
    }

    throw new RuntimeException("Syntax error");
  }
}
