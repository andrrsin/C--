package ast.expression;

import ast.program.AbstractLocatable;
import semantic.Visitor;

public class UnaryMinus extends AbstractExpression implements Expression {
    public Expression expression;

    public UnaryMinus(int line, int column, Expression expression){
        super(line,column);
        this.expression=expression;
    }

    public String toString(){
        return "Unary Minus (" + getLine() +", "+ getColumn() +"): - "+ expression.toString();
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> v, TP param) {
        return v.visit(this,param);
    }
}
