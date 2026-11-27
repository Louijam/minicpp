package cint.ast;

public record BinaryExpr(Expr left, Operator op, Expr right) implements Expr {

    public enum Operator {
        PLUS,
        MINUS
    }
}
