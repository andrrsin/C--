package ast.expression.literal;

import ast.expression.Expression;
import ast.program.AbstractLocatable;

public class RealLiteral extends AbstractLocatable implements Expression {
    private double value;
    public RealLiteral(int line, int column, double value){
        super(line,column);
        this.value = value;
    }

    public String toString(){
        return "Real Literal (" + getLine() +", "+ getColumn() +"):" + Double.toString(value);
    }
}
