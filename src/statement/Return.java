package statement;

import expression.Expression;
import program.AbstractLocatable;

public class Return extends AbstractLocatable implements Statement {
    private Expression expression;
    public Return(int line, int column, Expression expression){
        super(line,column);
        this.expression=expression;
    }
}
