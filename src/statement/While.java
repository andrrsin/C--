package statement;

import expression.Expression;
import program.AbstractLocatable;

import java.util.List;

public class While extends AbstractLocatable implements Statement {
    private Expression expression;
    private List<Statement> statements;
    public While(int line, int column, Expression expression, List<Statement> statements){
        super(line,column);
        this.expression=expression;
        this.statements=statements;
    }
}
