package ast.statement;

import ast.expression.Expression;
import ast.program.AbstractLocatable;
import semantic.Visitor;

public class Assignement extends AbstractStatement implements Statement {
    public Expression left;
    public Expression right;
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

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> v, TP param) {
        return v.visit(this,param);
    }
}
