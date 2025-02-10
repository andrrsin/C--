package statement;

import expression.Expression;
import program.AbstractLocatable;

public class FuncInvocation extends AbstractLocatable implements Statement {
    public FuncInvocation(int line, int column){
        super(line,column);
    }
}
