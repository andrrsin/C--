package statement;

import expression.Expression;
import program.AbstractLocatable;

public class Assignement extends AbstractLocatable implements Statement {
    private Expression left;
    private Expression right;
    public Assignement(int line, int column, Expression left,Expression right){
        super(line,column);
        this.left=left;
        this.right=right;
    }
}
