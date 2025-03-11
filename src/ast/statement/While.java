package ast.statement;

import ast.expression.Expression;
import ast.program.AbstractLocatable;
import semantic.Visitor;

import java.util.List;

public class While extends AbstractLocatable implements Statement {
    public Expression expression;
    public List<Statement> statements;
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

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> v, TP param) {
        return v.visit(this,param);
    }
}
