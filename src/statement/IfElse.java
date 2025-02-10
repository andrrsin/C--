package statement;

import expression.Expression;
import program.AbstractLocatable;

import java.util.List;

public class IfElse extends AbstractLocatable implements Statement {
    private Expression condition;
    private List<Statement> ifBody, elseBody;
    public IfElse(int line, int column, Expression condition, List<Statement> ifBody, List<Statement> elseBody){
        super(line,column);
        this.condition=condition;
        this.ifBody=ifBody;
        this.elseBody=elseBody;
    }
}
