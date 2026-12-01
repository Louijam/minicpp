// Generated from C:/Users/louis/Code Projects/IntellijProjects/Compilerbau/minicpp/src/main/antlr/Cexpr.g4 by ANTLR 4.13.2

package cexpr.antlr.gen;

import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link CexprParser}.
 */
public interface CexprListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link CexprParser#programm}.
	 * @param ctx the parse tree
	 */
	void enterProgramm(CexprParser.ProgrammContext ctx);
	/**
	 * Exit a parse tree produced by {@link CexprParser#programm}.
	 * @param ctx the parse tree
	 */
	void exitProgramm(CexprParser.ProgrammContext ctx);
	/**
	 * Enter a parse tree produced by {@link CexprParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterExpr(CexprParser.ExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link CexprParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitExpr(CexprParser.ExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link CexprParser#term}.
	 * @param ctx the parse tree
	 */
	void enterTerm(CexprParser.TermContext ctx);
	/**
	 * Exit a parse tree produced by {@link CexprParser#term}.
	 * @param ctx the parse tree
	 */
	void exitTerm(CexprParser.TermContext ctx);
	/**
	 * Enter a parse tree produced by {@link CexprParser#atom}.
	 * @param ctx the parse tree
	 */
	void enterAtom(CexprParser.AtomContext ctx);
	/**
	 * Exit a parse tree produced by {@link CexprParser#atom}.
	 * @param ctx the parse tree
	 */
	void exitAtom(CexprParser.AtomContext ctx);
}