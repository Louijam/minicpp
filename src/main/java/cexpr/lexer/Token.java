package cexpr.lexer;

public record Token(TokenKind kind, String lexeme) {
    public static Token from(TokenKind kind, String lexeme) {
        return new Token(kind, lexeme);
    }

    public static Token from(TokenKind kind) {
        return new Token(kind, "");
    }

    public enum TokenKind {
        PLUS,
        MINUS,
        MUL,
        DIV,
        LPAREN,
        RPAREN,
        SEMI,
        INT,
        EOF
    }
}
