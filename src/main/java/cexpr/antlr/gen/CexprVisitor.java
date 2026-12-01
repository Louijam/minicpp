// Generated from C:/Users/louis/Code Projects/IntellijProjects/Compilerbau/minicpp/src/main/antlr/Cexpr.g4 by ANTLR 4.13.2

package cexpr.antlr.gen;

import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link CexprParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface CexprVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link CexprParser#programm}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgramm(CexprParser.ProgrammContext ctx);
	/**
	 * Visit a parse tree produced by {@link CexprParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpr(CexprParser.ExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link CexprParser#term}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTerm(CexprParser.TermContext ctx);
	/**
	 * Visit a parse tree produced by {@link CexprParser#atom}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAtom(CexprParser.AtomContext ctx);
}