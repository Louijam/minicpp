
package cint.parser;

import cint.ast.AddExpr;
import cint.ast.SubExpr;
import cint.ast.Expr;
import cint.ast.IntLiteral;
import cint.lexer.Token;

import java.util.List;

public class ParserCint {

    private int current;
    private final List<Token> tokens;

    public ParserCint(List<Token> tokens) {
        this.tokens = tokens;
        current = 0;
    }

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

    public Expr parse() {
        Expr expr = parseExpr();

        if (isAtEnd()) {
            return expr;
        }

        throw new RuntimeException("Unexpected token: " + peek());
    }

    private Expr parseExpr() {
        Expr left = parseFactor();

        while (check(Token.TokenKind.PLUS)
                || check(Token.TokenKind.MINUS)) {

            Token operator = advance();
            Expr right = parseFactor();

            if (operator.kind() == Token.TokenKind.PLUS) {
                left = new AddExpr(left, right);
            } else {
                left = new SubExpr(left, right);
            }
        }

        return left;
    }

    private Expr parseFactor() {
        if (check(Token.TokenKind.INT)) {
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
