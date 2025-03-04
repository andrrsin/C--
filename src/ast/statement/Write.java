package ast.statement;

import ast.expression.Expression;
import ast.program.AbstractLocatable;

public class Write extends AbstractLocatable implements Statement {
    private Expression expression;
    public Write(int line, int column, Expression expression){
        super(line,column);
        this.expression=expression;
    }

    public String toString(){
        String aux = "Write (" + getLine() +", "+ getColumn() +"): ";
        aux+= expression.toString();
        return aux;
    }
}
