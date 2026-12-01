package cexpr.ast;

public sealed interface Expr permits IntLiteral, AddExpr, SubExpr, MulExpr, DivExpr, NegExpr {}
