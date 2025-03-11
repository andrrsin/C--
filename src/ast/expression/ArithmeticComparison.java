package ast.expression;

import ast.program.AbstractLocatable;
import semantic.Visitor;

public class ArithmeticComparison extends AbstractExpression implements Expression {
    private String operator;
    public Expression left;
    public Expression right;

    public ArithmeticComparison(int line, int column, String operator, Expression left, Expression right){
        super(line,column);
        this.operator = operator;
        this.left = left;
        this.right=right;
    }

    public String toString(){
        return  "Arithmetic Comparison (" + getLine() +", "+ getColumn() +"): " + left.toString() + " " + operator + " " + right.toString();
    }



    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> v, TP param) {
        return v.visit(this,param);
    }
}
