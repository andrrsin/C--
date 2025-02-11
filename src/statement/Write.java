package statement;

import expression.Expression;
import program.AbstractLocatable;

public class Write extends AbstractLocatable implements Statement {
    private Expression expression;
    public Write(int line, int column, Expression expression){
        super(line,column);
        this.expression=expression;
    }
}
