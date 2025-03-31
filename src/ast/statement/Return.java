package ast.statement;

import ast.expression.Expression;
import ast.program.AbstractLocatable;
import semantic.Visitor;

public class Return extends AbstractStatement implements Statement {
    public Expression expression;
    public Return(int line, int column, Expression expression){
        super(line,column);
        this.expression=expression;
    }

    public String toString(){
        String aux = "Return (" + getLine() +", "+ getColumn() +"): ";
        aux+= expression.toString();
        return aux;
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> v, TP param) {
        return v.visit(this,param);
    }
}
