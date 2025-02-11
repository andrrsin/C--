package expression;

import program.AbstractLocatable;

public class FieldAccess extends AbstractLocatable implements Expression {
    private Expression expression;
    private String variable;
    public FieldAccess(int line, int column, String variable,Expression expression){
        super(line,column);
        this.variable=variable;
        this.expression=expression;
    }
}
