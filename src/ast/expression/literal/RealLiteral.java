package ast.expression.literal;

import ast.expression.AbstractExpression;
import ast.expression.Expression;
import ast.program.AbstractLocatable;
import semantic.Visitor;

public class RealLiteral extends AbstractExpression implements Expression {
    private double value;
    public RealLiteral(int line, int column, double value){
        super(line,column);
        this.value = value;
    }

    public String toString(){
        return "Real Literal (" + getLine() +", "+ getColumn() +"):" + Double.toString(value);
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> v, TP param) {
        return v.visit(this,param);
    }
}
