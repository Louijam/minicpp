package cexpr.ast;

public record SubExpr(Expr left, Expr right) implements Expr {}
