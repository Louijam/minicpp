package cint.lexer;

import static cint.lexer.Token.TokenKind.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LexerCintTest {

    private final List<Token> expectedTokens =
            List.of(new Token(LPAREN, "("), new Token(INT, "12"), Token.from(EOF));
    private List<Token> scannedTokens;
    private LexerCint lexer;

    @BeforeEach
    void setup() {
        lexer = new LexerCint();
    }

    @Test
    void testScanWithoutWhitespacesOrComments() {
        scannedTokens = lexer.scan("(12");
        assertEquals(expectedTokens, scannedTokens);
    }

    @Test
    void testScanWithWhitespaces() {
        scannedTokens = lexer.scan("(   12\t\n");
        assertEquals(expectedTokens, scannedTokens);
    }

    @Test
    void testScanWithWhitespacesBeforeToken() {
        scannedTokens = lexer.scan("   \n\t(12");
        assertEquals(expectedTokens, scannedTokens);
    }

    @Test
    void testScanWhitCommentAfterToken() {
        scannedTokens = lexer.scan("(12 // Kommentar bis Zeilenende");
        assertEquals(expectedTokens, scannedTokens);
    }

    @Test
    void testScanWithCommentBeforeToken() {
        scannedTokens = lexer.scan("// Kommentar am Anfang\n(12");
        assertEquals(expectedTokens, scannedTokens);
    }

    @Test
    void testScanWithOnlyOneCommentSymbol() {
        // Ein einzelnes '/' ist kein gültiges Token in L-Int -> RuntimeException
        assertThrows(RuntimeException.class, () -> lexer.scan("(12 / 4"));
    }

    @Test
    void testScanWitoutEOFSource() {
        // Auch bei einem komplett leeren String liefert scan() ein EOF-Token
        scannedTokens = lexer.scan("");
        assertEquals(List.of(Token.from(EOF)), scannedTokens);
    }
}
