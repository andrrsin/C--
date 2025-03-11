package ast.expression;

import ast.program.AbstractLocatable;
import semantic.Visitor;

public class Modulus extends AbstractExpression implements Expression {
    public Expression left;
    public Expression right;
    public Modulus(int line, int column, Expression left, Expression right){
        super(line,column);

        this.left = left;
        this.right=right;
    }

    public String toString(){
        return "Modulus (" + getLine() +", "+ getColumn() +"): " + left.toString() + " % " + right.toString();
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> v, TP param) {
        return v.visit(this,param);
    }
}
