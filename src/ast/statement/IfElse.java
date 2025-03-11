package ast.statement;

import ast.expression.Expression;
import ast.program.AbstractLocatable;
import semantic.Visitor;

import java.util.List;

public class IfElse extends AbstractLocatable implements Statement {
    public Expression condition;
    public List<Statement> ifBody, elseBody;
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

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> v, TP param) {
        return v.visit(this,param);
    }
}
