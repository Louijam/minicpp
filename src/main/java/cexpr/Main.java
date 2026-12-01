package cexpr;

import cexpr.interpreter.InterpreterCint;
import cexpr.lexer.LexerCint;
import cexpr.parser.ParserCint;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        LexerCint lexer = new LexerCint();
        ParserCint parser = new ParserCint();
        InterpreterCint interpreter = new InterpreterCint();

	    List<String> list=List.of(
                "1 + 2 * 3",
        "(1 + 2) * 3",
        "8 / 4 / 2",
        "(8 / 4) / 2",
        "8 / (4 / 2)",
        "7 - 2 - 1",
        "7 - (2 - 1)",
                "-3 * 4",
                "-(3 * 4)",
                "-(1 + 2) * 3"
        );

        for (String quelltext:list){
            System.out.println(interpreter.eval(parser.parse(lexer.scan(quelltext))));
        }



    }
}
