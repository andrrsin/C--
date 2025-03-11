package ast.expression.literal;

import ast.expression.AbstractExpression;
import ast.expression.Expression;
import ast.program.AbstractLocatable;
import semantic.Visitor;

public class CharLiteral extends AbstractExpression implements Expression {
    private char value;
    public CharLiteral(int line, int column, char value){
        super(line,column);
        this.value = value;
    }

    public String toString(){
        return  "Char Literal (" + getLine() +", "+ getColumn() +"): " + Character.toString(value);
    }


    @Override
    public <TP, TR> TR accept(Visitor<TP, TR> v, TP param) {
        return v.visit(this,param);
    }
}
