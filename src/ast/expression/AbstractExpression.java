package ast.expression;

import ast.program.AbstractLocatable;

public abstract class AbstractExpression extends AbstractLocatable implements Expression{
    private Boolean lvalue;

    public AbstractExpression(int line, int column) {
        super(line, column);
    }

    public boolean getLvalue(){
        return lvalue;
    }

    public void setLvalue(Boolean lvalue){
        this.lvalue=lvalue;
    }

}
