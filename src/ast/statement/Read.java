package ast.statement;

import ast.expression.Expression;
import ast.program.AbstractLocatable;

public class Read extends AbstractLocatable implements Statement {
    private Expression expression;
    public Read(int line, int column, Expression expression){
        super(line,column);
        this.expression=expression;
    }
}
