package cexpr.lexer;

import static cexpr.lexer.Token.TokenKind.*;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class LexerCint {
    protected String source;
    protected int current;

    public List<Token> scan(String input) {
        source = input;
        current = 0;
        List<Token> tokens = new ArrayList<>();

        do tokens.add(nextToken());
        while (tokens.getLast().kind() != EOF);

        return tokens;
    }

    protected Token nextToken() {
        skipIrrelevant();

        if (!isAtEnd()) {
            char c = advance();

            if (Character.isDigit(c)) {
                String lexeme = c + readWhile(Character::isDigit);
                return Token.from(INT, lexeme);
            }

            return switch (c) {
                case '(' -> new Token(Token.TokenKind.LPAREN, "(");
                case '+' -> new Token(Token.TokenKind.PLUS, "+");
                case '-' -> new Token(Token.TokenKind.MINUS, "-");
                case '*' -> new Token(Token.TokenKind.MUL, "*");
                case '/' -> new Token(Token.TokenKind.DIV, "/");
                case ')' -> new Token(RPAREN, ")");

                default -> throw new RuntimeException("unexpected character");
            };
        }

        return Token.from(EOF);
    }

    protected boolean isAtEnd() {
        return current >= source.length();
    }

    protected char peek() {
        return peek(0);
    }

    protected char peek(int position) {

        if (position < 0 || current + position >= source.length()) return '\0';
        return source.charAt(current + position);
    }

    protected char advance() {
        return isAtEnd() ? '\0' : source.charAt(current++);
    }

    protected boolean skipIrrelevant() {
        int start = current;

        while (!isAtEnd()) {

            if (Character.isWhitespace(peek())) {
                readWhile(Character::isWhitespace);
            } else if (peek() == '/' && peek(1) == '/') {
                readWhile(c -> c != '\n');

            } else {
                break;
            }
        }

        return current > start;
    }

    protected String readWhile(Predicate<Character> pred) {
        StringBuilder sb = new StringBuilder();
        while (!isAtEnd() && pred.test(peek())) sb.append(advance());
        return sb.toString();
    }
}
