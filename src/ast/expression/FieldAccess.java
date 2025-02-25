package ast.expression;

import ast.program.AbstractLocatable;

public class FieldAccess extends AbstractLocatable implements Expression {
    private Expression expression;
    private String variable;
    public FieldAccess(int line, int column, Expression expression,String variable){
        super(line,column);
        this.variable=variable;
        this.expression=expression;
    }
}
