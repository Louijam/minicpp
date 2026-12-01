package cexpr.ast;

public record MulExpr(Expr left, Expr right) implements Expr {}
