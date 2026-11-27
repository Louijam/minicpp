package cint.parser;

import cint.ast.Expr;
import cint.lexer.LexerCint;
import cint.lexer.Token;

import java.beans.Expression;
import java.util.ArrayList;
import java.util.List;

public class ParserCint {

	private int current;
	private List<Token> tokens;

	public Expr parse(List<Token> tokens){
		this.tokens=tokens; current=0;


	}






}
