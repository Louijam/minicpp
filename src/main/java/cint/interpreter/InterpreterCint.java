package cint.interpreter;

import cint.ast.AddExpr;
import cint.ast.Expr;
import cint.ast.IntLiteral;
import cint.ast.SubExpr;

public class InterpreterCint {
    public Value eval(Expr expr) {
        return switch (expr) {
            case IntLiteral(var v) -> new IntVal(v);

            case AddExpr(var l, var r) -> {
                int a = asInt(eval(l));
                int b = asInt(eval(r));
                yield new IntVal(a + b);
            }

            case SubExpr(var l, var r) -> {
                int a = asInt(eval(l));
                int b = asInt(eval(r));
                yield new IntVal(a - b);
            }

            default -> throw new RuntimeException("Unknown expression: " + expr);
        };
    }

    protected int asInt(Value v) {
        if (v instanceof IntVal(int val)) {
            return val;
        }
        throw new RuntimeException("number expected");
    }
}
