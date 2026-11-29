package cint.ast;

public sealed interface Expr permits IntLiteral, AddExpr, SubExpr, BinaryExpr {}
