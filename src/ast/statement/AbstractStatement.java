package ast.statement;

import ast.program.AbstractLocatable;
import ast.type.Type;
import semantic.Visitor;

public abstract class AbstractStatement extends AbstractLocatable implements Statement{
    public Type returnType;

    public AbstractStatement(int line, int column) {
        super(line, column);
    }

    @Override
    public Type getReturnType() {
        return returnType;
    }

    public void setReturnType(Type returnType) {
        this.returnType = returnType;
    }
}
