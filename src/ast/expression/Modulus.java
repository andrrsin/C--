package ast.expression;

import ast.program.AbstractLocatable;

public class Modulus extends AbstractLocatable implements Expression {
    private Expression left;
    private Expression right;
    public Modulus(int line, int column, Expression left, Expression right){
        super(line,column);

        this.left = left;
        this.right=right;
    }

    public String toString(){
        return "Modulus (" + getLine() +", "+ getColumn() +"): " + left.toString() + " % " + right.toString();
    }
}
