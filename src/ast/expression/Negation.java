package ast.expression;

import ast.program.AbstractLocatable;

public class Negation extends AbstractLocatable implements Expression {
    private Expression expression;

    public Negation(int line, int column, Expression expression){
        super(line,column);
        this.expression=expression;
    }

    public String toString(){
        return "Negation(" + getLine() +", "+ getColumn() +"): !"+ expression.toString();
    }
}
