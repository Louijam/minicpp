package cexpr.ast;

public record DivExpr(Expr left, Expr right) implements Expr {}
