package ast.statement;

import ast.expression.Expression;
import ast.program.AbstractLocatable;

public class Return extends AbstractLocatable implements Statement {
    private Expression expression;
    public Return(int line, int column, Expression expression){
        super(line,column);
        this.expression=expression;
    }

    public String toString(){
        String aux = "Return (" + getLine() +", "+ getColumn() +"): ";
        aux+= expression.toString();
        return aux;
    }
}
