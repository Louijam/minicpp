package cexpr;

import cexpr.interpreter.InterpreterCint;
import cexpr.lexer.LexerCint;
import cexpr.parser.ParserCint;

public class Main {
    public static void main(String[] args) {
        String quelltext = "2+4";
        LexerCint lexer = new LexerCint();
        ParserCint parser = new ParserCint();
        InterpreterCint interpreter = new InterpreterCint();

        System.out.println(interpreter.eval(parser.parse(lexer.scan(quelltext))));
    }
}
