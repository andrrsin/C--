package ast.statement;

import ast.expression.Expression;
import ast.program.AbstractLocatable;

public class Assignement extends AbstractLocatable implements Statement {
    private Expression left;
    private Expression right;
    public Assignement(int line, int column, Expression left,Expression right){
        super(line,column);
        this.left=left;
        this.right=right;
    }

    public String toString(){
        String aux = "Assignment (" + getLine() +", "+ getColumn() +"): ";
        aux+= left.toString() + right.toString();
        return aux;
    }
}
