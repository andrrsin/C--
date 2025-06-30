package ast.expression;

import ast.program.AbstractLocatable;
import ast.program.Locatable;
import ast.type.ErrorType;
import ast.type.Int;
import ast.type.Type;
import semantic.Visitor;

public class ArrayIndexer extends AbstractExpression implements Expression {

    public Expression left;
    public Expression right;
    public ArrayIndexer(int line, int column, Expression left, Expression right){
        super(line,column);
        this.left = left;
        this.right=right;
    }

    public String toString(){
        return  "Array Indexer (" + getLine() +", "+ getColumn() +"): "+ left.toString() + "[" + right.toString()+"]";
    }



    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> v, TP param) {
        return v.visit(this,param);
    }
}
