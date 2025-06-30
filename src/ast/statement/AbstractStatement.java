package ast.statement;

import ast.program.AbstractLocatable;
import ast.type.Type;
import semantic.Visitor;

public abstract class AbstractStatement extends AbstractLocatable implements Statement{

    public AbstractStatement(int line, int column) {
        super(line, column);
    }

}
