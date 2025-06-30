package ast.expression;

import ast.program.AbstractLocatable;
import ast.type.Type;

public abstract class AbstractExpression extends AbstractLocatable implements Expression{
    private Boolean lvalue;
    public Type type;

    public AbstractExpression(int line, int column) {
        super(line, column);
    }

    public boolean getLvalue(){
        return lvalue;
    }

    public void setLvalue(Boolean lvalue){
        this.lvalue=lvalue;
    }

    @Override
    public Type getType() {
        return type;
    }
}
