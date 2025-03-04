package ast.expression;

import ast.program.AbstractLocatable;

public class ArrayIndexer extends AbstractLocatable implements Expression {

    private Expression left;
    private Expression right;
    public ArrayIndexer(int line, int column, Expression left, Expression right){
        super(line,column);
        this.left = left;
        this.right=right;
    }

    public String toString(){
        return  "Array Indexer (" + getLine() +", "+ getColumn() +"): "+ left.toString() + "[" + right.toString()+"]";
    }
}
