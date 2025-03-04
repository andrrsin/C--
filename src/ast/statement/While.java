package ast.statement;

import ast.expression.Expression;
import ast.program.AbstractLocatable;

import java.util.List;

public class While extends AbstractLocatable implements Statement {
    private Expression expression;
    private List<Statement> statements;
    public While(int line, int column, Expression expression, List<Statement> statements){
        super(line,column);
        this.expression=expression;
        this.statements=statements;
    }

    public String toString(){
        String aux = "While (" + getLine() +", "+ getColumn() +"): ";
        aux+= "Condition " + expression.toString();
        return aux;
    }
}
