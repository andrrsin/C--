package ast.expression;

import ast.program.AbstractLocatable;
import semantic.Visitor;

public class ArithmeticExpression extends AbstractExpression implements Expression {

    private String operator;
    public Expression left;
    public Expression right;
    private ArithmeticExpression(int line, int column, String operator, Expression left, Expression right){
        super(line,column);
        this.operator = operator;
        this.left = left;
        this.right=right;
    }

    public static Expression create(int line, int column, String operator, Expression left, Expression right){
        if(operator.equals("%"))
            return  new Modulus(line,column,left,right);
        return new ArithmeticExpression(line,column,operator,left,right);
    }

    public String toString(){
        return "Arithmetic Expression (" + getLine() +", "+ getColumn() +"): " + left.toString() + " " + operator + " " + right.toString();
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> v, TP param) {
        return v.visit(this,param);
    }
}
