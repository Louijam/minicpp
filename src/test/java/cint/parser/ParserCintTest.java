
package cint.parser;

import cint.ast.AddExpr;
import cint.ast.SubExpr;
import cint.ast.Expr;
import cint.ast.IntLiteral;
import cint.lexer.LexerCint;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ParserCintTest {

    private Expr parse(String input) {
        LexerCint lexer = new LexerCint();
        return new ParserCint(lexer.scan(input)).parse();
    }

    // Integer

    @Test
    void parseInteger() {
        Expr expr = parse("42");

        assertInstanceOf(IntLiteral.class, expr);
    }

    @Test
    void parseZero() {
        Expr expr = parse("0");

        assertInstanceOf(IntLiteral.class, expr);
    }

    // Addition und Subtraktion

    @Test
    void parseAddition() {
        Expr expr = parse("1 + 2");

        assertInstanceOf(AddExpr.class, expr);
    }

    @Test
    void parseSubtraction() {
        Expr expr = parse("10 - 5");

        assertInstanceOf(SubExpr.class, expr);
    }

    @Test
    void parseMultipleOperations() {
        Expr expr = parse("1 + 2 - 3 + 4");

        assertInstanceOf(AddExpr.class, expr);
    }

    // Klammern

    @Test
    void parseParentheses() {
        Expr expr = parse("(1 + 2)");

        assertInstanceOf(AddExpr.class, expr);
    }

    @Test
    void parseNestedParentheses() {
        Expr expr = parse("((1 + 2))");

        assertInstanceOf(AddExpr.class, expr);
    }

    @Test
    void parseComplexExpression() {
        Expr expr = parse("(10 - 5) + (3 + 2)");

        assertInstanceOf(AddExpr.class, expr);
    }

    // Leerzeichen und Kommentare

    @Test
    void parseWithWhitespace() {
        Expr expr = parse("  10   +   20  ");

        assertInstanceOf(AddExpr.class, expr);
    }

    @Test
    void parseWithComments() {
        Expr expr = parse("10 + 20 // comment");

        assertInstanceOf(AddExpr.class, expr);
    }

    // Syntaxfehler

    @Test
    void rejectMissingOperand() {
        assertThrows(RuntimeException.class,
                () -> parse("1 +"));
    }

    @Test
    void rejectMissingClosingParenthesis() {
        assertThrows(RuntimeException.class,
                () -> parse("(1 + 2"));
    }

    @Test
    void rejectUnexpectedToken() {
        assertThrows(RuntimeException.class,
                () -> parse("1 2"));
    }

    @Test
    void rejectEmptyParentheses() {
        assertThrows(RuntimeException.class,
                () -> parse("()"));
    }

    @Test
    void rejectInvalidCharacter() {
        assertThrows(RuntimeException.class,
                () -> parse("1 + a"));
    }
}
