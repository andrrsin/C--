package ast.expression;

import ast.program.AbstractLocatable;
import ast.type.Type;

public class Cast extends AbstractLocatable implements Expression {
    private Expression expression;
    private Type castType;

    public Cast(int line, int column, Type castType,Expression expression){
        super(line,column);
        this.castType=castType;
        this.expression=expression;
    }

    public String toString(){
        return  "Cast (" + getLine() +", "+ getColumn() +"): ("+ castType.toString() + ") " + expression.toString();
    }
}
