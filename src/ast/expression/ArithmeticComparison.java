package ast.expression;

import ast.program.AbstractLocatable;

public class ArithmeticComparison extends AbstractLocatable implements Expression {
    private String operator;
    private Expression left;
    private Expression right;
    public ArithmeticComparison(int line, int column, String operator, Expression left, Expression right){
        super(line,column);
        this.operator = operator;
        this.left = left;
        this.right=right;
    }

    public String toString(){
        return  "Arithmetic Comparison (" + getLine() +", "+ getColumn() +"): " + left.toString() + " " + operator + " " + right.toString();
    }
}
