package ast.expression.literal;

import ast.expression.AbstractExpression;
import ast.expression.Expression;
import ast.program.AbstractLocatable;
import semantic.Visitor;

public class IntLiteral extends AbstractExpression implements Expression {
    private int value;
    public IntLiteral(int line, int column, int value){
        super(line,column);
        this.value = value;
    }

    public String toString(){
        return "Integer Literal (" + getLine() +", "+ getColumn() +"): " + Integer.toString(value);
    }

    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> v, TP param) {
        return v.visit(this,param);
    }
}
