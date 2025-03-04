package ast.statement;

import ast.expression.Expression;
import ast.program.AbstractLocatable;

import java.util.List;

public class IfElse extends AbstractLocatable implements Statement {
    private Expression condition;
    private List<Statement> ifBody, elseBody;
    public IfElse(int line, int column, Expression condition, List<Statement> ifBody, List<Statement> elseBody){
        super(line,column);
        this.condition=condition;
        this.ifBody=ifBody;
        this.elseBody=elseBody;
    }

    public String toString(){
        String aux = "If Else (" + getLine() +", "+ getColumn() +"): ";
        aux+= "Condition" + condition.toString();
        return aux;
    }
}
