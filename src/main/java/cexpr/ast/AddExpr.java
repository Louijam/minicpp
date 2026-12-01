package cexpr.ast;

public record AddExpr(Expr left, Expr right) implements Expr {}
