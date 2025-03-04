package ast.expression.literal;

import ast.expression.Expression;
import ast.program.AbstractLocatable;

public class IntLiteral extends AbstractLocatable implements Expression {
    private int value;
    public IntLiteral(int line, int column, int value){
        super(line,column);
        this.value = value;
    }

    public String toString(){
        return "Integer Literal (" + getLine() +", "+ getColumn() +"): " + Integer.toString(value);
    }
}
