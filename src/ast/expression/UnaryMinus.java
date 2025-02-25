package ast.expression;

import ast.program.AbstractLocatable;

public class UnaryMinus extends AbstractLocatable implements Expression {
    private Expression expression;

    public UnaryMinus(int line, int column, Expression expression){
        super(line,column);
        this.expression=expression;
    }
}
